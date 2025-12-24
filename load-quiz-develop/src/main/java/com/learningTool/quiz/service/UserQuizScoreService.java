package com.learningTool.quiz.service;

import java.util.List;
import com.learningTool.quiz.model.UserQuizScore;

public interface UserQuizScoreService {

	boolean createQuizScore(UserQuizScore userQuizScore);

	UserQuizScore updateScore(UserQuizScore userQuizScore);

	String getScoreIdsByUserId(String userId);

	UserQuizScore getScoreById(String scoreId);

	List<UserQuizScore> getScoresByUserId(String userId);

	List<UserQuizScore> getScoresByQuizId(String quizId);

	List<UserQuizScore> getAllScores();
}