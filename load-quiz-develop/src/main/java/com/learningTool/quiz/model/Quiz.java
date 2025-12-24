package com.learningTool.quiz.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quiz {

    @Size(max = 20)
    private String quizId;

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

    @NotBlank(message = "Question text is required")
    private String question;

    private String hint1;
    private String hint2;
    private String hint3;
    private String answer;

    @NotBlank(message = "Question type is required")
    @Size(max = 30)
    private String questionType;

    @Min(value = 1, message = "Score points must be at least 1")
    private Integer scorePoints;

    @Min(value = 1, message = "Weightage must be at least 1")
    private Integer weightage;

    @NotBlank(message = "Complexity is required")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Complexity must be HIGH, MEDIUM, or LOW")
    private String complexity;

    @Pattern(regexp = "[YN]", message = "Use Y or N")
    private String hideAnswer;

    @Pattern(regexp = "[YN]", message = "Use Y or N")
    private String hideHint;

    @Pattern(regexp = "[YN]", message = "Use Y or N")
    private String masterList;

    @Pattern(regexp = "[YN]", message = "Use Y or N")
    private String mustAttend;

    @Pattern(regexp = "[YN]", message = "Use Y or N")
    private String negativeMark;

    @Min(value = 0, message = "Negative value cannot be less than 0")
    private Integer negativeValue;
    
    private List<QuizOptions> quizOptions;

    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
    private String createdBy;
    private String updatedBy;
}