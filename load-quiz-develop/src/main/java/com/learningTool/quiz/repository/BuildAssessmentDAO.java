package com.learningTool.quiz.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.learningTool.quiz.model.AssessmentQuestionVO;
import com.learningTool.quiz.model.QuestionLanguageDetailVO;
import com.learningTool.quiz.model.TestCaseVO;
import com.learningTool.quiz.util.AuditLogsUtil;
import com.learningTool.quiz.util.SQLPropertiesUtil;

import java.sql.SQLException;
import java.util.List;

@Repository
public class BuildAssessmentDAO {

	private static final Logger logger = LoggerFactory.getLogger(BuildAssessmentDAO.class);
	private static final String ACTIVITY_NAME = "PROGRAMMING_QUESTION_PACKAGE_MODULE";

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private SQLPropertiesUtil sqlPropertiesUtil;

	@Autowired
	private AuditLogsUtil auditLogsUtil;

	private String query(String key) {
		return sqlPropertiesUtil.get(key);
	}

	@Transactional
	public Boolean createQuestion(AssessmentQuestionVO q, String userId, String roleId) throws SQLException {
		logger.info("Executing createQuestion for Title: {} by User: {}", q.getTitle(), userId);
		String questionId = q.getAssessmentQuestionId();

		int rowCount = jdbcTemplate.update(query("assessment.question.insert"), questionId, q.getTitle(),
				q.getParentType(), q.getTopicId(), q.getSubTopicId(), q.getCourseId(), q.getDescription(),
				q.getDifficulty().name(), q.getLanguagesSupportedJson(), q.getCommonStarterCode(),
				q.getCommonSolutionTemplate(), q.getTagsJson(),
				java.sql.Timestamp.valueOf(java.time.LocalDateTime.now()), userId);

		if (rowCount > 0) {
			// Save child associations
			if (q.getTestCases() != null)
				saveTestCases(questionId, q.getTestCases());
			if (q.getLanguageDetails() != null)
				saveLanguageDetails(questionId, q.getLanguageDetails());

			// 3. Audit only after everything succeeded
			auditLogsUtil.safeLogAudit(userId, roleId, "CREATE", ACTIVITY_NAME + " - ID: " + questionId);

			logger.info("Audit logged successfully for CREATE action on ID: {}", questionId);
			return true;
		}
		return false;
	}

	@Transactional
	public boolean updateQuestion(AssessmentQuestionVO q, String userId, String roleId) throws SQLException {
		logger.info("Executing updateQuestion for ID: {} by User: {}", q.getAssessmentQuestionId(), userId);

		int rowsAffected = jdbcTemplate.update(query("assessment.question.update"), q.getTitle(), q.getParentType(),
				q.getTopicId(), q.getSubTopicId(), q.getCourseId(), q.getDescription(), q.getDifficulty().name(),
				q.getLanguagesSupportedJson(), q.getCommonStarterCode(), q.getCommonSolutionTemplate(), q.getTagsJson(),
				java.sql.Timestamp.valueOf(java.time.LocalDateTime.now()), userId, q.getAssessmentQuestionId());

		if (rowsAffected > 0) {
			// Sync Child Tables
			jdbcTemplate.update(query("testcase.delete_by_question"), q.getAssessmentQuestionId());
			saveTestCases(q.getAssessmentQuestionId(), q.getTestCases());

			jdbcTemplate.update(query("lang_detail.delete_by_question"), q.getAssessmentQuestionId());
			saveLanguageDetails(q.getAssessmentQuestionId(), q.getLanguageDetails());

			// 3. Audit only after everything succeeded
			auditLogsUtil.safeLogAudit(userId, roleId, "UPDATE",
					ACTIVITY_NAME + " - ID: " + q.getAssessmentQuestionId());

			logger.info("Audit logged successfully for UPDATE action on ID: {}", q.getAssessmentQuestionId());
			return true;
		}
		return false;
	}

	@Transactional
	public boolean deleteById(String assessmentId, String userId, String roleId) throws SQLException {
		logger.info("Executing deleteById for Assessment ID: {} by User: {}", assessmentId, userId);

		int result = jdbcTemplate.update(query("assessment.question.delete_by_assessment"), assessmentId);

		if (result > 0) {
			// 3. Audit only after everything succeeded
			auditLogsUtil.safeLogAudit(userId, roleId, "DELETE", ACTIVITY_NAME + " - Assessment ID: " + assessmentId);

			logger.info("Audit logged successfully for DELETE action on Assessment ID: {}", assessmentId);
			return true;
		}
		return false;
	}

	private void populateChildren(AssessmentQuestionVO vo) {
		String questionId = vo.getAssessmentQuestionId();

		// Fetch Test Cases
		List<TestCaseVO> testCases = jdbcTemplate.query(query("testcase.select_by_question"),
				new BeanPropertyRowMapper<>(TestCaseVO.class), questionId);
		vo.setTestCases(testCases);

		// Fetch Language Details
		List<QuestionLanguageDetailVO> details = jdbcTemplate.query(query("lang_detail.select_by_question"),
				new BeanPropertyRowMapper<>(QuestionLanguageDetailVO.class), questionId);
		vo.setLanguageDetails(details);
	}

	private void saveTestCases(String questionId, List<TestCaseVO> testCases) {
		for (TestCaseVO tc : testCases) {
			jdbcTemplate.update(query("testcase.insert"), questionId, tc.getInput(), tc.getExpectedOutput(),
					tc.isSample());
		}
	}

	private void saveLanguageDetails(String questionId, List<QuestionLanguageDetailVO> details) {
		for (QuestionLanguageDetailVO detail : details) {
			jdbcTemplate.update(query("lang.detail.insert"), questionId, detail.getLanguage(), detail.getStarterCode(),
					detail.getSolutionTemplate());
		}
	}

	public AssessmentQuestionVO findByAssessmentId(String assessmentId) {
		return jdbcTemplate.queryForObject(query("assessment.question.select.by.assessment"),
				new BeanPropertyRowMapper<>(AssessmentQuestionVO.class), assessmentId);
	}

	public List<AssessmentQuestionVO> findByCourseId(String courseId) {
		logger.info("Fetching assessment questions for Course ID: {}", courseId);

		try {
			// 1. Fetch the list of questions from the main table
			List<AssessmentQuestionVO> questions = jdbcTemplate.query(query("assessment.question.select_by_course"),
					new BeanPropertyRowMapper<>(AssessmentQuestionVO.class), courseId);

			// 2. Iterate through each question to fetch and set its child associations
			if (questions != null && !questions.isEmpty()) {
				questions.forEach(this::populateChildren);
				logger.info("Successfully retrieved {} questions for Course ID: {}", questions.size(), courseId);
			} else {
				logger.debug("No questions found for Course ID: {}", courseId);
			}

			return questions;

		} catch (Exception e) {
			logger.error("Error occurred while fetching questions for course {}: {}", courseId, e.getMessage());
			// Return an empty list or throw a custom exception depending on your
			// architecture
			return java.util.Collections.emptyList();
		}
	}
}
