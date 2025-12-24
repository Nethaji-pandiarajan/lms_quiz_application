package com.learningTool.quiz.repository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.learningTool.quiz.model.UserPoints;
import com.learningTool.quiz.model.UserPointsTransaction;
import com.learningTool.quiz.util.SQLPropertiesUtil;

@Repository
public class UserPointsDAO {

	private static final Logger logger = LoggerFactory.getLogger(UserPointsDAO.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private SQLPropertiesUtil sql;

	private String q(String key) {
		return sql.get(key);
	}

	/* ---------------- CREATE ---------------- */
	public boolean createPoints(UserPoints userPoints) {

		try {
			int rows = jdbcTemplate.update(q("userpoints.insert"), userPoints.getUserPointsId(), userPoints.getUserId(),
					userPoints.getSubscriptionId(), userPoints.getTotalPoints());
			return rows > 0;

		} catch (Exception e) {
			logger.error("Error saving quiz points : {}", userPoints, e);
			return false;
		}
	}

	/* ---------------- UPDATE ---------------- */
	public UserPoints updatePoints(UserPoints userPoints) {

		try {
			jdbcTemplate.update(q("userpoints.update"), userPoints.getTotalPoints(), userPoints.getUserId());
			return getPointsById(userPoints.getUserId());
		} catch (Exception e) {
			logger.error("Error updating userPoints: {}", userPoints, e);
			return null;
		}
	}

	/* ---------------- GET BY ID ---------------- */
	public UserPoints getPointsById(String id) {
		List<UserPoints> list = jdbcTemplate.query(q("userpoints.getByUserId"),
				new BeanPropertyRowMapper<>(UserPoints.class), id);
		return list.isEmpty() ? null : list.get(0);
	}

	/* ---------------- TRANSACTION INSERT ---------------- */
	public boolean insertTransaction(UserPointsTransaction t) {
		int rows = jdbcTemplate.update(q("userPointsTransaction.insert"), t.getTransactionId(), t.getUserPointsId(),
				t.getPointsChange(), t.getReason());
		return rows > 0;
	}

	/* ---------------- TRANSACTION BY POINTS ID ---------------- */
	public List<UserPointsTransaction> getTransactionsByPointsId(String id) {
		return jdbcTemplate.query(q("userPointsTransaction.getByPointsId"),
				new BeanPropertyRowMapper<>(UserPointsTransaction.class), id);
	}

}
