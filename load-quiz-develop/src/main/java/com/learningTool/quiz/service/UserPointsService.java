package com.learningTool.quiz.service;

import java.util.List;

import com.learningTool.quiz.model.UserPointsTransactionVO;
import com.learningTool.quiz.model.UserPointsVO;

public interface UserPointsService {

	boolean createPoints(UserPointsVO userPoints);

	UserPointsVO updatePoints(UserPointsVO userPoints);

	UserPointsVO getPointsById(String id);

	List<UserPointsTransactionVO> getTransactionsByPointsId(String userPointsId);

	boolean addTransaction(UserPointsTransactionVO transaction);

}
