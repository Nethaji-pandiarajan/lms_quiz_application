package com.learningTool.quiz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCaseVO {

	@Size(max = 20)
	private String testCaseId;

	@Size(max = 20)
	private String assessmentQuestionId;

	@NotBlank(message = "Input is required")
	private String input;

	@NotBlank(message = "Expected output is required")
	private String expectedOutput;

	private boolean sample;
}
