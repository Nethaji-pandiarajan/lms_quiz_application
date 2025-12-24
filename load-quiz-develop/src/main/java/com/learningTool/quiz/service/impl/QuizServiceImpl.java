package com.learningTool.quiz.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learningTool.quiz.model.Quiz;
import com.learningTool.quiz.model.QuizOptions;
import com.learningTool.quiz.repository.QuizDAO;
import com.learningTool.quiz.service.QuizService;
import com.learningTool.quiz.util.ServiceUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class QuizServiceImpl implements QuizService {

	@Autowired
	private QuizDAO quizDAO;

	@Autowired
	private ServiceUtil serviceUtil;

	@Override
	public boolean createQuiz(Quiz quiz, String userId, String roleId) throws Exception {
		prepareAndValidateQuiz(quiz, userId);
		return quizDAO.saveQuiz(quiz, userId, roleId);
	}

	@Override
	public boolean updateQuiz(Quiz quiz, String userId, String roleId) {
		prepareAndValidateQuiz(quiz, userId);
		return quizDAO.updateQuiz(quiz, userId, roleId);
	}

	@Override
	public Quiz getQuizById(String quizId) {
		return quizDAO.getQuizById(quizId);
	}

	@Override
	public List<Quiz> getQuizByCourseId(String courseId) {
		List<Quiz> quizzes = quizDAO.getQuizByCourseId(courseId);
		shuffleQuiz(quizzes);
		return quizzes;
	}

	@Override
	public List<Quiz> getQuizBySubTopicId(String subTopicId) {
		List<Quiz> quizzes = quizDAO.getQuizBySubTopicId(subTopicId);
		shuffleQuiz(quizzes);
		return quizzes;
	}

	@Override
	public boolean deleteQuizById(String quizId, String userId, String roleId) {
		return quizDAO.deleteQuizById(quizId, userId, roleId);
	}

	@Override
	public boolean deleteQuizByCourseId(String courseId, String userId, String roleId) {
		return quizDAO.deleteQuizByCourseId(courseId, userId, roleId);
	}

	@Override
	public boolean deleteQuizBySubTopicId(String subTopicId, String userId, String roleId) {
		return quizDAO.deleteQuizBySubTopicId(subTopicId, subTopicId, subTopicId);
	}

	public List<Quiz> shuffleQuiz(List<Quiz> quizzes) {

		Collections.shuffle(quizzes);
		for (Quiz quiz : quizzes) {
			if (quiz.getQuizOptions() != null) {
				Collections.shuffle(quiz.getQuizOptions());
			}
		}
		return quizzes;
	}

	private void prepareAndValidateQuiz(Quiz quiz, String userId) {

		// 1. Generate Quiz ID if missing
		if (serviceUtil.isEmpty(quiz.getQuizId())) {
			quiz.setQuizId(serviceUtil.generateUUID("QUIZ"));
		}

		// 2. Business Logic: Link Parent IDs based on Type
		if ("TOPIC".equalsIgnoreCase(quiz.getParentType()) && serviceUtil.isEmpty(quiz.getTopicId())) {
			throw new IllegalArgumentException("topicId is required for parentType TOPIC");
		} else if ("SUBTOPIC".equalsIgnoreCase(quiz.getParentType()) && serviceUtil.isEmpty(quiz.getSubTopicId())) {
			throw new IllegalArgumentException("subTopicId is required for parentType SUBTOPIC");
		}

		// 3. Set Audit fields if missing
		if (serviceUtil.isEmpty(quiz.getCreatedBy())) {
			quiz.setCreatedBy(userId);
		}
		quiz.setUpdatedBy(userId);

		// 4. Handle Quiz Options
		if (quiz.getQuizOptions() != null && !quiz.getQuizOptions().isEmpty()) {
			boolean hasCorrect = false;

			for (QuizOptions opt : quiz.getQuizOptions()) {
				// Generate Option ID
				if (serviceUtil.isEmpty(opt.getOptionId())) {
					opt.setOptionId(serviceUtil.generateUUID("QOPT"));
				}

				// Critical: Map child to parent ID
				opt.setQuizId(quiz.getQuizId());

				// Sync Audit fields
				opt.setCreatedBy(userId);
				opt.setUpdatedBy(userId);

				if ("Y".equalsIgnoreCase(opt.getIsCorrect())) {
					hasCorrect = true;
				}
			}

			// Cross-field logic check
			if (!hasCorrect && !"SHORT ANSWERS".equalsIgnoreCase(quiz.getQuestionType())) {
				throw new IllegalArgumentException("At least one option must be marked correct (isCorrect='Y')");
			}
		}
	}
}
