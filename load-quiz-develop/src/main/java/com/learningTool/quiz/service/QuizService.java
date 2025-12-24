package com.learningTool.quiz.service;

import java.util.List;

import com.learningTool.quiz.model.Quiz;

public interface QuizService {

	boolean createQuiz(Quiz quiz,String userId, String roleId) throws Exception;

	boolean updateQuiz(Quiz quiz,String userId, String roleId);

	boolean deleteQuizById(String quizId,String userId, String roleId);

	boolean deleteQuizByCourseId(String courseId,String userId, String roleId);

	boolean deleteQuizBySubTopicId(String subTopicId,String userId, String roleId);

	Quiz getQuizById(String quizId);

	List<Quiz> getQuizByCourseId(String courseId);

	List<Quiz> getQuizBySubTopicId(String subTopicId);

}