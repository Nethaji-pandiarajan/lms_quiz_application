package com.learningTool.quiz.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssessmentQuestionVO {

	@Size(max = 20)
	private String assessmentQuestionId;

	@NotBlank(message = "Title is required")
	@Size(min = 5, max = 255, message = "Title must be between 5 and 255 characters")
	private String title;

	@NotBlank(message = "Parent type is required")
	@Pattern(regexp = "TOPIC|SUBTOPIC", message = "Parent type must be TOPIC or SUBTOPIC")
	private String parentType;

	@Size(max = 20)
	private String topicId;

	@Size(max = 20)
	private String subTopicId;

	@NotBlank(message = "Course ID is required")
	@Size(max = 20)
	private String courseId;

	@NotBlank(message = "Description is required")
	private String description;

	@NotNull(message = "Difficulty level must be specified")
	private AssessmentDifficultyEnums difficulty;

	@NotBlank(message = "Supported languages must be provided as a JSON string")
	private String languagesSupportedJson;

	private String commonStarterCode;
	private String commonSolutionTemplate;

	private String tagsJson;

	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	private String createdBy;
	private String updatedBy;

	// ----- associations -----

	@Valid
	@NotNull(message = "Test cases list cannot be null")
	@Size(min = 2, message = "At least 2 test cases are required")
	private List<TestCaseVO> testCases;

	@Valid
	private List<QuestionLanguageDetailVO> languageDetails;
}