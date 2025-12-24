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

import com.learningTool.quiz.model.UserPoints;
import com.learningTool.quiz.model.UserPointsTransaction;
import com.learningTool.quiz.service.UserPointsService;

@Validated
@RestController
@RequestMapping("/userpoints")
public class UserPointsController {

	@Autowired
	private UserPointsService userPointsService;

	private static final int MAX_ID_SIZE = 20;

	@PostMapping("/create")
	public ResponseEntity<String> createPoints(@Valid @RequestBody UserPoints userPoints) {
		return userPointsService.createPoints(userPoints) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}	

	@PutMapping("/update/{userId}")
	public ResponseEntity<UserPoints> updatePoints(
	        @PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String userId,
	        @Valid @RequestBody UserPoints userPoints) {

	    // Ensure the object has the ID from the path before passing to service
	    userPoints.setUserId(userId); 
	    
	    UserPoints updated = userPointsService.updatePoints(userPoints);
	    return updated != null ? ResponseEntity.ok(updated)
	            : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserPoints> getPointsById(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String id) {

		UserPoints data = userPointsService.getPointsById(id);
		return data != null ? ResponseEntity.ok(data) : ResponseEntity.notFound().build();
	}

	@GetMapping("/transactions/{userPointsId}")
	public ResponseEntity<List<UserPointsTransaction>> getTransactions(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String userPointsId) {

		List<UserPointsTransaction> transactions = userPointsService.getTransactionsByPointsId(userPointsId);
		return ResponseEntity.ok(transactions);
	}
	
	@PostMapping(path = "/addTransaction", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> addTransaction(@Valid @RequestBody UserPointsTransaction transaction) {
		return userPointsService.addTransaction(transaction) ? ResponseEntity.ok("success")
				: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed");
	}
}