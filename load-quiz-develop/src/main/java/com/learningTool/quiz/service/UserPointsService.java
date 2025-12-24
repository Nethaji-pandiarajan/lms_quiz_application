package com.learningTool.quiz.service;

import java.util.List;

import com.learningTool.quiz.model.UserPoints;
import com.learningTool.quiz.model.UserPointsTransaction;

public interface UserPointsService {

	boolean createPoints(UserPoints userPoints);

	UserPoints updatePoints(UserPoints userPoints);

	UserPoints getPointsById(String id);

	List<UserPointsTransaction> getTransactionsByPointsId(String userPointsId);

	boolean addTransaction(UserPointsTransaction transaction);

}
