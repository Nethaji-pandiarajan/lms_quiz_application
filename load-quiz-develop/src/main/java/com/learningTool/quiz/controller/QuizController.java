package com.learningTool.quiz.controller;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.learningTool.quiz.model.QuizVO;
import com.learningTool.quiz.service.QuizService;

@Validated
@RestController
@RequestMapping("/quiz/")
public class QuizController {

	private static final int MAX_ID_SIZE = 20;

	@Autowired
	private QuizService quizService;

	@PostMapping(path = "createQuiz", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> createQuiz(@Valid @RequestBody QuizVO quiz,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) throws Exception {

		return quizService.createQuiz(quiz, userId, roleId) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

	@PutMapping(path = "updateQuiz/{quizId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> updateQuiz(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String quizId,
			@Valid @RequestBody QuizVO quiz, @RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) {

		quiz.setQuizId(quizId);
		return quizService.updateQuiz(quiz, userId, roleId) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

	@GetMapping(path = "/getQuizById/{quizId}")
	public ResponseEntity<QuizVO> getQuizById(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String quizId) {

		QuizVO quiz = quizService.getQuizById(quizId);
		return quiz != null ? ResponseEntity.ok(quiz) : ResponseEntity.notFound().build();
	}

	@GetMapping(path = "/getQuizByCourseId/{courseId}")
	public ResponseEntity<List<QuizVO>> getQuizByCourseId(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String courseId) {

		return ResponseEntity.ok(quizService.getQuizByCourseId(courseId));
	}

	@GetMapping(path = "/getQuizBySubTopic/{subTopicId}")
	public ResponseEntity<List<QuizVO>> getQuizBySubTopicId(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String subTopicId) {

		return ResponseEntity.ok(quizService.getQuizBySubTopicId(subTopicId));
	}

	@DeleteMapping(path = "/deleteQuizById/{quizId}")
	public ResponseEntity<String> deleteQuizById(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String quizId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) {

		return quizService.deleteQuizById(quizId, userId, roleId) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

	@DeleteMapping(path = "/deleteQuizByCourseId/{courseId}")
	public ResponseEntity<String> deleteQuizByCourseId(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String courseId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) {

		return quizService.deleteQuizByCourseId(courseId, userId, roleId) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

	@DeleteMapping(path = "/deleteQuizBySubTopic/{subTopicId}")
	public ResponseEntity<String> deleteQuizBySubTopic(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String subTopicId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) {

		return quizService.deleteQuizBySubTopicId(subTopicId, userId, roleId) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

}