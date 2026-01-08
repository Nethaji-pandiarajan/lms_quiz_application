package com.learningTool.quiz.model;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserQuizScoreVO {

    @Size(max = 20)
    private String userQuizScoreId;

    @NotBlank(message = "User ID is required")
    @Size(max = 20)
    private String userId;

    @NotBlank(message = "Quiz ID is required")
    @Size(max = 20)
    private String quizId;

    @NotBlank(message = "Subscription ID is required")
    @Size(max = 20)
    private String subscriptionId;

    @NotBlank(message = "Course ID is required")
    @Size(max = 20)
    private String courseId;

    @Size(max = 20)
    private String topicId; // Nullable if subTopicId is provided

    @Size(max = 20)
    private String subTopicId; // Nullable if topicId is provided

    @Min(value = 1, message = "Attempt number must be at least 1")
    private Integer attemptNumber;

    @NotNull(message = "Obtained score is required")
    private Integer obtainedScore;

    private Integer negativeScore;

    private Integer quizDuration;

    private Integer quizTimeTaken;

    @NotNull(message = "Total questions count is required")
    private Integer totalQuestions;

    private Integer attemptedQuestions;

    @NotBlank(message = "isPassed flag is required")
    @Pattern(regexp = "^[YN]$", message = "isPassed must be 'Y' or 'N'")
    private String isPassed;

    @Size(max = 2)
    private String grade;

    private LocalDateTime createdOn;

    private LocalDateTime updatedOn;
}