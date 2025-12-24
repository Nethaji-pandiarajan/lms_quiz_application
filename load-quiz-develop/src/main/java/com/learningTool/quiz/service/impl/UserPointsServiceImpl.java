package com.learningTool.quiz.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learningTool.quiz.model.UserPoints;
import com.learningTool.quiz.model.UserPointsTransaction;
import com.learningTool.quiz.repository.UserPointsDAO;
import com.learningTool.quiz.service.UserPointsService;

@Service
public class UserPointsServiceImpl implements UserPointsService {

	@Autowired
	private UserPointsDAO userPointsDAO;

	@Override
	public boolean createPoints(UserPoints userPoints) {
		return userPointsDAO.createPoints(userPoints);
	}

	@Override
	public UserPoints updatePoints(UserPoints userPoints) {
		return userPointsDAO.updatePoints(userPoints);
	}

	@Override
	public UserPoints getPointsById(String id) {
		return userPointsDAO.getPointsById(id);
	}

	@Override
	public List<UserPointsTransaction> getTransactionsByPointsId(String id) {
		return userPointsDAO.getTransactionsByPointsId(id);
	}

	@Override
	public boolean addTransaction(UserPointsTransaction transaction) {
		return userPointsDAO.insertTransaction(transaction);
	}

}
