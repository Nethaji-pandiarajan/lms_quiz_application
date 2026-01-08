package com.learningTool.quiz.model;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizOptionsVO {

	@Size(max = 20)
	private String optionId;

	@NotBlank(message = "Quiz ID is required")
	@Size(max = 20)
	private String quizId;

	@Size(max = 100, message = "Label cannot exceed 100 characters")
	private String optionLabel; // A, B, C, 1, 2, etc.

	@NotBlank(message = "Option text cannot be empty")
	private String optionText; // Actual option content

	private String optionValue; // Correct key / mapping value

	@Min(value = 0, message = "Sequence order must be 0 or greater")
	private Integer sequenceOrder; // For drag & drop, ordering

	@NotBlank(message = "isCorrect flag is required")
	@Pattern(regexp = "^[YN]$", message = "isCorrect must be either 'Y' or 'N'")
	private String isCorrect; // Y / N

	private LocalDateTime createdOn;

	private LocalDateTime updatedOn;

	private String createdBy;

	private String updatedBy;

}