package com.learningTool.quiz.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learningTool.quiz.model.UserQuizScoreVO;
import com.learningTool.quiz.repository.UserQuizScoreDAO;
import com.learningTool.quiz.service.UserQuizScoreService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserQuizScoreServiceImpl implements UserQuizScoreService {

	@Autowired
	private UserQuizScoreDAO userQuizScoreDAO;

	@Override
	public boolean createQuizScore(UserQuizScoreVO userQuizScore) {
		return userQuizScoreDAO.saveUserQuizScore(userQuizScore);
	}

	@Override
	public UserQuizScoreVO updateScore(UserQuizScoreVO userQuizScore) {
		boolean updated = userQuizScoreDAO.updateScore(userQuizScore);
		return updated ? userQuizScore : null;
	}

	@Override
	public String getScoreIdsByUserId(String userId) {
		return userQuizScoreDAO.getScoreIdByUserId(userId);
	}

	@Override
	public UserQuizScoreVO getScoreById(String scoreId) {
		return userQuizScoreDAO.getUserQuizScoreById(scoreId);
	}

	@Override
	public List<UserQuizScoreVO> getScoresByUserId(String userId) {
		return userQuizScoreDAO.getScoresByUserId(userId);
	}

	@Override
	public List<UserQuizScoreVO> getScoresByQuizId(String quizId) {
		return userQuizScoreDAO.getScoresByQuizId(quizId);
	}

	@Override
	public List<UserQuizScoreVO> getAllScores() {
		return userQuizScoreDAO.getAllScores();
	}

}
