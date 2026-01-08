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
public class UserPointsVO {

	@Size(max = 20)
	private String userPointsId;

	@NotBlank(message = "User ID is required")
	@Size(max = 20)
	private String userId;

	@Size(max = 20)
	private String subscriptionId;

	@NotNull(message = "Total points value is required")
	@Min(value = 0, message = "Total points cannot be negative")
	private Integer totalPoints; // Current balance

	private LocalDateTime createdOn;

	private LocalDateTime updatedOn;
}