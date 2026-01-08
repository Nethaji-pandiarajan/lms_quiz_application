package com.learningTool.quiz.repository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.learningTool.quiz.model.UserPointsTransactionVO;
import com.learningTool.quiz.model.UserPointsVO;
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
	public boolean createPoints(UserPointsVO userPoints) {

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
	public UserPointsVO updatePoints(UserPointsVO userPoints) {

		try {
			jdbcTemplate.update(q("userpoints.update"), userPoints.getTotalPoints(), userPoints.getUserId());
			return getPointsById(userPoints.getUserId());
		} catch (Exception e) {
			logger.error("Error updating userPoints: {}", userPoints, e);
			return null;
		}
	}

	/* ---------------- GET BY ID ---------------- */
	public UserPointsVO getPointsById(String id) {
		List<UserPointsVO> list = jdbcTemplate.query(q("userpoints.getByUserId"),
				new BeanPropertyRowMapper<>(UserPointsVO.class), id);
		return list.isEmpty() ? null : list.get(0);
	}

	/* ---------------- TRANSACTION INSERT ---------------- */
	public boolean insertTransaction(UserPointsTransactionVO t) {
		int rows = jdbcTemplate.update(q("userPointsTransaction.insert"), t.getTransactionId(), t.getUserPointsId(),
				t.getPointsChange(), t.getReason());
		return rows > 0;
	}

	/* ---------------- TRANSACTION BY POINTS ID ---------------- */
	public List<UserPointsTransactionVO> getTransactionsByPointsId(String id) {
		return jdbcTemplate.query(q("userPointsTransaction.getByPointsId"),
				new BeanPropertyRowMapper<>(UserPointsTransactionVO.class), id);
	}

}
