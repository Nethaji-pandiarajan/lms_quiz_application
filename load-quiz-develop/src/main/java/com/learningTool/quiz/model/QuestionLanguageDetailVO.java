package com.learningTool.quiz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionLanguageDetailVO {

	@Size(max = 20)
	private String languageDetailId;

	@Size(max = 20)
	private String assessmentQuestionId;

	@NotNull(message = "Language is required")
	private String language; // e.g., JAVA, PYTHON

	@NotBlank(message = "Starter code is required")
	private String starterCode;

	@NotBlank(message = "Solution template is required")
	private String solutionTemplate;
}
