package com.learningTool.quiz.service;

import java.util.List;
import com.learningTool.quiz.model.UserQuizScoreVO;

public interface UserQuizScoreService {

	boolean createQuizScore(UserQuizScoreVO userQuizScore);

	UserQuizScoreVO updateScore(UserQuizScoreVO userQuizScore);

	String getScoreIdsByUserId(String userId);

	UserQuizScoreVO getScoreById(String scoreId);

	List<UserQuizScoreVO> getScoresByUserId(String userId);

	List<UserQuizScoreVO> getScoresByQuizId(String quizId);

	List<UserQuizScoreVO> getAllScores();
}