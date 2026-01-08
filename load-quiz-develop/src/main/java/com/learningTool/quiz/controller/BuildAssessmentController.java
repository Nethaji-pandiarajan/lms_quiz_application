package com.learningTool.quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.learningTool.quiz.model.AssessmentQuestionVO;
import com.learningTool.quiz.service.BuildAssessmentService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Validated
@RestController
@RequestMapping("/assessments")
public class BuildAssessmentController {

	private static final int MAX_ID_SIZE = 20;

	@Autowired
	private BuildAssessmentService assessmentService;

	@PostMapping(path = "createAssessment", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> createAssessment(@Valid @RequestBody AssessmentQuestionVO assessment,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) throws Exception { // Added throws Exception

		try {
			boolean isCreated = assessmentService.createAssessment(assessment, userId, roleId);
			return isCreated ? ResponseEntity.ok("success")
					: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed to create assessment");
		} catch (Exception e) {
			// This propagates to your Global Exception Handler if you have one
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
		}
	}

	@PutMapping(path = "updateAssessment/{assessmentId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> updateAssessment(@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String assessmentId,
			@Valid @RequestBody AssessmentQuestionVO assessment,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) throws Exception { // Added throws Exception

		try {
			assessment.setAssessmentQuestionId(assessmentId);
			boolean isUpdated = assessmentService.updateAssessment(assessment, userId, roleId);
			return isUpdated ? ResponseEntity.ok("success")
					: ResponseEntity.status(HttpStatus.NOT_FOUND).body("Assessment not found or update failed");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Update error: " + e.getMessage());
		}
	}

	@GetMapping(path = "/getAssessmentById/{assessmentId}")
	public ResponseEntity<AssessmentQuestionVO> getAssessmentById(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String assessmentId) {

		// No 'throws Exception' needed here if the service method handles it internally
		AssessmentQuestionVO assessment = assessmentService.getAssessmentById(assessmentId);
		return assessment != null ? ResponseEntity.ok(assessment) : ResponseEntity.notFound().build();
	}

	@GetMapping(path = "/getAssessmentByCourseId/{courseId}")
	public ResponseEntity<List<AssessmentQuestionVO>> getAssessmentByCourseId(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String courseId) {
		return ResponseEntity.ok(assessmentService.getAssessmentsByCourseId(courseId));
	}

	@DeleteMapping(path = "/deleteAssessmentById/{assessmentId}")
	public ResponseEntity<String> deleteAssessmentById(
			@PathVariable @NotBlank @Size(max = MAX_ID_SIZE) String assessmentId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String userId,
			@RequestParam @NotBlank @Size(max = MAX_ID_SIZE) String roleId) throws Exception { // Added throws Exception

		try {
			boolean isDeleted = assessmentService.deleteAssessmentById(assessmentId, userId, roleId);
			return isDeleted ? ResponseEntity.ok("success")
					: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("failed to delete assessment");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
		}
	}
}
