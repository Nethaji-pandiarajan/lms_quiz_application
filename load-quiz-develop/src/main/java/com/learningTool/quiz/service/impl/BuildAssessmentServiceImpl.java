package com.learningTool.quiz.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.learningTool.quiz.model.AssessmentQuestionVO;
import com.learningTool.quiz.repository.BuildAssessmentDAO;
import com.learningTool.quiz.service.BuildAssessmentService;
import com.learningTool.quiz.util.ServiceUtil;

@Service
public class BuildAssessmentServiceImpl implements BuildAssessmentService {

	private static final Logger logger = LoggerFactory.getLogger(BuildAssessmentServiceImpl.class);

	@Autowired
	private BuildAssessmentDAO buildAssessmentDAO;

	@Autowired
	private ServiceUtil serviceUtil;

	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean createAssessment(AssessmentQuestionVO assessment, String userId, String roleId) throws Exception {
		try {
			if (assessment.getTitle() == null || assessment.getTitle().trim().isEmpty()) {
				throw new IllegalArgumentException("Assessment title cannot be empty");
			}

			assessment.setCreatedBy(userId);

			if (serviceUtil.isEmpty(assessment.getAssessmentQuestionId())) {
				assessment.setAssessmentQuestionId(serviceUtil.generateUUID("ASMNT"));
			}

			return buildAssessmentDAO.createQuestion(assessment, userId, roleId);
		} catch (Exception e) {
			logger.error("Error creating assessment: {}", e.getMessage());
			throw e;
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean updateAssessment(AssessmentQuestionVO assessment, String userId, String roleId) throws Exception {
		try {
			// Check existence
			AssessmentQuestionVO existing = getAssessmentById(assessment.getAssessmentQuestionId());
			if (existing == null) {
				logger.warn("Update failed: Assessment ID {} not found", assessment.getAssessmentQuestionId());
				return false;
			}

			assessment.setUpdatedBy(userId);
			return buildAssessmentDAO.updateQuestion(assessment, userId, roleId);
		} catch (Exception e) {
			logger.error("Error updating assessment ID {}: {}", assessment.getAssessmentQuestionId(), e.getMessage());
			throw e;
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean deleteAssessmentById(String assessmentId, String userId, String roleId) throws Exception {
		try {
			if (!"ADMIN".equalsIgnoreCase(roleId)) {
				throw new RuntimeException("Unauthorized: Only admins can delete assessments.");
			}

			return buildAssessmentDAO.deleteById(assessmentId, userId, roleId);
		} catch (Exception e) {
			logger.error("Error deleting assessment ID {}: {}", assessmentId, e.getMessage());
			throw e;
		}
	}

	@Override
	public AssessmentQuestionVO getAssessmentById(String assessmentId) {
		try {
			return buildAssessmentDAO.findByAssessmentId(assessmentId);
		} catch (Exception e) {
			logger.error("Assessment not found for ID {}: {}", assessmentId, e.getMessage());
			return null; // Controller will handle 404
		}
	}

	@Override
	public List<AssessmentQuestionVO> getAssessmentsByCourseId(String courseId) {
		return buildAssessmentDAO.findByCourseId(courseId);
	}

	@Override
	public List<AssessmentQuestionVO> getAllAssessments() {
		// Assuming findByCourseId(null) or a dedicated findAll exists in DAO
		return null;
	}
}