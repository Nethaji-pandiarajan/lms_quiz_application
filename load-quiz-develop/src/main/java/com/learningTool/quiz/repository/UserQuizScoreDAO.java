package com.learningTool.quiz.repository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.learningTool.quiz.model.UserQuizScore;
import com.learningTool.quiz.util.SQLPropertiesUtil;

@Repository
public class UserQuizScoreDAO {

	private static final Logger logger = LoggerFactory.getLogger(QuizDAO.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private SQLPropertiesUtil sqlPropertiesUtil;

	/** Helper to load SQL from properties */
	private String query(String key) {
		return sqlPropertiesUtil.get(key);
	}

	/* -------------------- CREATE -------------------- */

	public boolean saveUserQuizScore(UserQuizScore userQuizScore) {

		try {

			int rows = jdbcTemplate.update(query("userquizscore.insert"), userQuizScore.getUserQuizScoreId(),
					userQuizScore.getUserId(), userQuizScore.getQuizId(), userQuizScore.getSubscriptionId(),
					userQuizScore.getCourseId(), userQuizScore.getTopicId(), userQuizScore.getSubTopicId(),
					userQuizScore.getAttemptNumber(), userQuizScore.getObtainedScore(),
					userQuizScore.getNegativeScore(), userQuizScore.getQuizDuration(), userQuizScore.getQuizTimeTaken(),
					userQuizScore.getTotalQuestions(), userQuizScore.getAttemptedQuestions(),
					userQuizScore.getIsPassed(), userQuizScore.getGrade());

			return rows > 0;
		} catch (Exception e) {
			logger.error("Error saving quiz score: {}", userQuizScore, e);
			return false;
		}
	}

	/* -------------------- UPDATE -------------------- */

	public boolean updateScore(UserQuizScore userQuizScore) {
		try {

			return jdbcTemplate.update(query("userquizscore.insert"), userQuizScore.getObtainedScore(),
					userQuizScore.getNegativeScore(), userQuizScore.getQuizDuration(), userQuizScore.getQuizTimeTaken(),
					userQuizScore.getAttemptedQuestions(), userQuizScore.getIsPassed(), userQuizScore.getGrade(),
					userQuizScore.getUserQuizScoreId()) > 0;

		} catch (Exception e) {
			logger.error("Error Updating quiz score: {}", userQuizScore, e);
			return false;
		}
	}

	/* -------------------- GET BY ID -------------------- */

	public UserQuizScore getUserQuizScoreById(String scoreId) {
		List<UserQuizScore> list = jdbcTemplate.query(query("userquizscore.getById"),
				new BeanPropertyRowMapper<>(UserQuizScore.class), scoreId);
		return list.isEmpty() ? null : list.get(0);
	}

	/* -------------------- GET SCORES BY USER -------------------- */

	public List<UserQuizScore> getScoresByUserId(String userId) {
		return jdbcTemplate.query(query("userquizscore.getByUser"), new BeanPropertyRowMapper<>(UserQuizScore.class),
				userId);
	}

	/* -------------------- GET SCORES BY QUIZ -------------------- */

	public List<UserQuizScore> getScoresByQuizId(String quizId) {
		return jdbcTemplate.query(query("userquizscore.getByQuiz"), new BeanPropertyRowMapper<>(UserQuizScore.class),
				quizId);
	}

	/* -------------------- GET ALL SCORES -------------------- */

	public List<UserQuizScore> getAllScores() {
		return jdbcTemplate.query(query("userquizscore.getAll"), new BeanPropertyRowMapper<>(UserQuizScore.class));
	}

	/* -------------------- GET SCORE IDS BY USER -------------------- */

	public String getScoreIdByUserId(String userId) {
		return jdbcTemplate.queryForObject(query("getIdsByUser"), String.class, userId);
	}

}
