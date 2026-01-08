package com.learningTool.quiz.repository;

import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.learningTool.quiz.model.QuizVO;
import com.learningTool.quiz.model.QuizOptionsVO;
import com.learningTool.quiz.util.AuditLogsUtil;
import com.learningTool.quiz.util.SQLPropertiesUtil;

@Repository
public class QuizDAO {

	private static final Logger logger = LoggerFactory.getLogger(QuizDAO.class);

	private static final String ACTIVITY_NAME = "QUIZ_MODULE";

	@Autowired
	private SQLPropertiesUtil sqlPropertiesUtil;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private AuditLogsUtil auditLogsUtil;

	/** Helper to load SQL from properties */
	private String query(String key) {
		return sqlPropertiesUtil.get(key);
	}

	/**
	 * -------------------------- SAVE QUIZ --------------------------
	 * 
	 * @throws Exception
	 */
	@Transactional
	public boolean saveQuiz(QuizVO quiz, String userId, String roleId) throws Exception {
		try {

			// 1. Insert Quiz
			int rows = jdbcTemplate.update(query("quiz.insert"), quiz.getQuizId(), quiz.getParentType(),
					quiz.getTopicId(), quiz.getSubTopicId(), quiz.getCourseId(), quiz.getQuestion(), quiz.getHint1(),
					quiz.getHint2(), quiz.getHint3(), quiz.getAnswer(), quiz.getQuestionType(), quiz.getScorePoints(),
					quiz.getWeightage(), quiz.getComplexity(), quiz.getHideAnswer(), quiz.getHideHint(),
					quiz.getMasterList(), quiz.getMustAttend(), quiz.getNegativeMark(), quiz.getNegativeValue(),
					quiz.getCreatedBy(), quiz.getUpdatedBy());

			if (rows <= 0) {
				return false;
			}

			// 2. Insert Quiz Options (if exists)
			if (quiz.getQuizOptions() != null) {
				for (QuizOptionsVO opt : quiz.getQuizOptions()) {

					// ensure quizId is attached
					opt.setQuizId(quiz.getQuizId());

					jdbcTemplate.update(query("quizoptions.insert"), opt.getOptionId(), opt.getQuizId(),
							opt.getOptionLabel(), opt.getOptionText(), opt.getOptionValue(), opt.getSequenceOrder(),
							opt.getIsCorrect(), opt.getCreatedBy(), opt.getUpdatedBy());
				}
			}

			// 3. Audit only after everything succeeded
			auditLogsUtil.safeLogAudit(userId, roleId, "CREATE", ACTIVITY_NAME);

			return true;

		} catch (Exception e) {
			logger.error("Error saving quiz: {}", quiz, e);
			throw e;
		}
	}

	/**
	 * -------------------------- UPDATE QUIZ --------------------------
	 */
	@Transactional
	public boolean updateQuiz(QuizVO quiz, String userId, String roleId) {
		try {

			// ---------------- UPDATE MAIN QUIZ ----------------
			int rows = jdbcTemplate.update(query("quiz.update"), quiz.getParentType(), quiz.getTopicId(),
					quiz.getSubTopicId(), quiz.getCourseId(), quiz.getQuestion(), quiz.getHint1(), quiz.getHint2(),
					quiz.getHint3(), quiz.getAnswer(), quiz.getQuestionType(), quiz.getScorePoints(),
					quiz.getWeightage(), quiz.getComplexity(), quiz.getHideAnswer(), quiz.getHideHint(),
					quiz.getMasterList(), quiz.getMustAttend(), quiz.getNegativeMark(), quiz.getNegativeValue(),
					quiz.getUpdatedBy(), quiz.getQuizId());

			if (rows == 0) {
				return false;
			}

			// ---------------- DELETE OLD OPTIONS ----------------
			jdbcTemplate.update(query("quizoptions.deleteByQuizId"), quiz.getQuizId());

			// ---------------- INSERT NEW OPTIONS ----------------
			if (quiz.getQuizOptions() != null) {
				for (QuizOptionsVO opt : quiz.getQuizOptions()) {

					// quizId must always match main quiz
					opt.setQuizId(quiz.getQuizId());

					jdbcTemplate.update(query("quizoptions.insert"), opt.getOptionId(), opt.getQuizId(),
							opt.getOptionLabel(), opt.getOptionText(), opt.getOptionValue(), opt.getSequenceOrder(),
							opt.getIsCorrect(), opt.getCreatedBy(), opt.getUpdatedBy());
				}
			}

			auditLogsUtil.safeLogAudit(userId, roleId, "UPDATE", ACTIVITY_NAME);
			return true;

		} catch (Exception e) {
			logger.error("Error updating quiz: {}", quiz, e);
			return false;
		}
	}

	public QuizVO getQuizById(String quizId) {
		try {
			QuizVO quiz = jdbcTemplate.queryForObject(query("quiz.getById"), new BeanPropertyRowMapper<>(QuizVO.class),
					quizId);

			// Load quiz options
			if (quiz != null) {
				List<QuizOptionsVO> options = getOptionsByQuizId(quizId);
				quiz.setQuizOptions(options);
			}

			return quiz;

		} catch (Exception e) {
			logger.error("Error fetching quiz by ID: {}", quizId, e);
			return null;
		}
	}

	public List<QuizVO> getQuizByCourseId(String courseId) {
		return getQuizList(query("quiz.getByCourseId"), courseId);
	}

	public List<QuizVO> getQuizBySubTopicId(String subTopicId) {
		return getQuizList(query("quiz.getBySubTopicId"), subTopicId);
	}

	private List<QuizVO> getQuizList(String sql, String param) {
		try {
			// Step 1: Fetch all quizzes
			List<QuizVO> quizzes = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(QuizVO.class), param);

			if (quizzes.isEmpty())
				return Collections.emptyList();

			// Step 2: Extract quizIds
			List<String> quizIds = quizzes.stream().map(QuizVO::getQuizId).toList();

			// Step 3: Fetch all options for these quizIds
			String optionSql = "SELECT * FROM quiz_options WHERE quizId IN ("
					+ quizIds.stream().map(id -> "?").collect(Collectors.joining(",")) + ")";

			List<QuizOptionsVO> options = jdbcTemplate.query(optionSql, ps -> {
				for (int i = 0; i < quizIds.size(); i++) {
					ps.setString(i + 1, quizIds.get(i));
				}
			}, new BeanPropertyRowMapper<>(QuizOptionsVO.class));

			// Step 4: Group options by quizId
			Map<String, List<QuizOptionsVO>> optionsMap = options.stream()
					.collect(Collectors.groupingBy(QuizOptionsVO::getQuizId));

			// Step 5: Attach options to each quiz
			quizzes.forEach(q -> q.setQuizOptions(optionsMap.getOrDefault(q.getQuizId(), Collections.emptyList())));

			return quizzes;

		} catch (Exception e) {
			logger.error("Error fetching quiz list with options. Param={}", param, e);
			return Collections.emptyList();
		}
	}

	/**
	 * -------------------------- DELETE QUIZ --------------------------
	 */
	public boolean deleteQuizById(String quizId, String userId, String roleId) {
		return executeDelete("BY_ID", quizId, userId, roleId, "DELETE");
	}

	public boolean deleteQuizByCourseId(String courseId, String userId, String roleId) {
		return executeDelete("BY_COURSE", courseId, userId, roleId, "DELETE_BY_COURSE");
	}

	public boolean deleteQuizBySubTopicId(String subTopicId, String userId, String roleId) {
		return executeDelete("BY_SUBTOPIC", subTopicId, userId, roleId, "DELETE_BY_SUBTOPIC");
	}

	@Transactional
	private boolean executeDelete(String deleteType, String param, String userId, String roleId, String action) {
		try {

			if (deleteType.equals("BY_ID")) {
				// 1) Delete quiz options first
				jdbcTemplate.update(query("quizoptions.deleteByQuizId"), param);

				// 2) Delete main quiz
				int rows = jdbcTemplate.update(query("quiz.deleteById"), param);

				if (rows > 0)
					auditLogsUtil.safeLogAudit(userId, roleId, action, ACTIVITY_NAME);

				return rows > 0;
			}

			if (deleteType.equals("BY_COURSE")) {
				// Fetch all quizIds for this course
				List<String> quizIds = jdbcTemplate.queryForList(query("quiz.getIdsByCourseId"), String.class, param);

				// Delete all related options
				for (String id : quizIds) {
					jdbcTemplate.update(query("quizoptions.deleteByQuizId"), id);
				}

				// Delete all quizzes
				int rows = jdbcTemplate.update(query("quiz.deleteByCourseId"), param);

				if (rows > 0)
					auditLogsUtil.safeLogAudit(userId, roleId, action, ACTIVITY_NAME);

				return rows > 0;
			}

			if (deleteType.equals("BY_SUBTOPIC")) {
				// Fetch all quizIds for this subTopic
				List<String> quizIds = jdbcTemplate.queryForList(query("quiz.getIdsBySubTopicId"), String.class, param);

				// Delete all related options first
				for (String id : quizIds) {
					jdbcTemplate.update(query("quizoptions.deleteByQuizId"), id);
				}

				// Delete quizzes
				int rows = jdbcTemplate.update(query("quiz.deleteBySubTopicId"), param);

				if (rows > 0)
					auditLogsUtil.safeLogAudit(userId, roleId, action, ACTIVITY_NAME);

				return rows > 0;
			}

			return false;

		} catch (Exception e) {
			logger.error("Error executing delete {} for param {}", action, param, e);
			return false;
		}
	}

	public List<QuizOptionsVO> getOptionsByQuizId(String quizId) {
		return jdbcTemplate.query(query("quizoptions.getByQuizId"), new BeanPropertyRowMapper<>(QuizOptionsVO.class),
				quizId);
	}

}
