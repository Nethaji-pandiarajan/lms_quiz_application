package com.learningTool.quiz.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learningTool.quiz.model.UserPointsTransactionVO;
import com.learningTool.quiz.model.UserPointsVO;
import com.learningTool.quiz.repository.UserPointsDAO;
import com.learningTool.quiz.service.UserPointsService;

@Service
public class UserPointsServiceImpl implements UserPointsService {

	@Autowired
	private UserPointsDAO userPointsDAO;

	@Override
	public boolean createPoints(UserPointsVO userPoints) {
		return userPointsDAO.createPoints(userPoints);
	}

	@Override
	public UserPointsVO updatePoints(UserPointsVO userPoints) {
		return userPointsDAO.updatePoints(userPoints);
	}

	@Override
	public UserPointsVO getPointsById(String id) {
		return userPointsDAO.getPointsById(id);
	}

	@Override
	public List<UserPointsTransactionVO> getTransactionsByPointsId(String id) {
		return userPointsDAO.getTransactionsByPointsId(id);
	}

	@Override
	public boolean addTransaction(UserPointsTransactionVO transaction) {
		return userPointsDAO.insertTransaction(transaction);
	}

}
