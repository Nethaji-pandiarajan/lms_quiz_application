package com.learningTool.quiz.service;

import java.util.List;

import com.learningTool.quiz.model.QuizVO;

public interface QuizService {

	boolean createQuiz(QuizVO quiz,String userId, String roleId) throws Exception;

	boolean updateQuiz(QuizVO quiz,String userId, String roleId);

	boolean deleteQuizById(String quizId,String userId, String roleId);

	boolean deleteQuizByCourseId(String courseId,String userId, String roleId);

	boolean deleteQuizBySubTopicId(String subTopicId,String userId, String roleId);

	QuizVO getQuizById(String quizId);

	List<QuizVO> getQuizByCourseId(String courseId);

	List<QuizVO> getQuizBySubTopicId(String subTopicId);

}