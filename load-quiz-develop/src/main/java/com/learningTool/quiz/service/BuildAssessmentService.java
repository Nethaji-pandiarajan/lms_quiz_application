package com.learningTool.quiz.service;

import java.util.List;

import com.learningTool.quiz.model.AssessmentQuestionVO;

public interface BuildAssessmentService {

	boolean createAssessment(AssessmentQuestionVO assessment, String userId, String roleId) throws Exception;

	boolean updateAssessment(AssessmentQuestionVO assessment, String userId, String roleId) throws Exception;

	boolean deleteAssessmentById(String assessmentId, String userId, String roleId) throws Exception;

	AssessmentQuestionVO getAssessmentById(String assessmentId);

	List<AssessmentQuestionVO> getAssessmentsByCourseId(String courseId);

	List<AssessmentQuestionVO> getAllAssessments();
}
