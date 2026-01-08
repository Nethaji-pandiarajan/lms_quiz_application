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

import com.learningTool.quiz.model.UserQuizScoreVO;
import com.learningTool.quiz.service.UserQuizScoreService;

@Validated
@RestController
@RequestMapping("/userquizscore/")
public class UserQuizScoreController {

	private static final int MAX_ID_SIZE = 20;

	@Autowired
	private UserQuizScoreService userQuizScoreService;

	@PostMapping(path = "createQuizScore", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> createUserQuizScore(@Valid @RequestBody UserQuizScoreVO userQuizScore) {
		return userQuizScoreService.createQuizScore(userQuizScore) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}

	@PutMapping(path = "updateScores/{scoreId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<UserQuizScoreVO> updateScore(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String scoreId,
			@Valid @RequestBody UserQuizScoreVO userQuizScore) {

		userQuizScore.setUserQuizScoreId(scoreId);
		return ResponseEntity.ok(userQuizScoreService.updateScore(userQuizScore));
	}

	@GetMapping(path = "/getScoreIdByUserId/{userId}")
	public ResponseEntity<String> getScoreIdByUserId(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String userId) {
		String scoreId = userQuizScoreService.getScoreIdsByUserId(userId);
		return ResponseEntity.ok(scoreId);
	}

	/*
	 * @GetMapping("/{scoreId}") public ResponseEntity<UserQuizScore>
	 * getScore(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String scoreId) {
	 * return ResponseEntity.ok(userQuizScoreService.getScoreById(scoreId)); }
	 */

	@GetMapping("/by-user/{userId}")
	public ResponseEntity<List<UserQuizScoreVO>> getScoresByUser(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String userId) {
		return ResponseEntity.ok(userQuizScoreService.getScoresByUserId(userId));
	}

	@GetMapping("/by-quiz/{quizId}")
	public ResponseEntity<List<UserQuizScoreVO>> getScoresByQuiz(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String quizId) {
		return ResponseEntity.ok(userQuizScoreService.getScoresByQuizId(quizId));
	}

	@GetMapping
	public ResponseEntity<List<UserQuizScoreVO>> getAllScores() {
		return ResponseEntity.ok(userQuizScoreService.getAllScores());
	}
}