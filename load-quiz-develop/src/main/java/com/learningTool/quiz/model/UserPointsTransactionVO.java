package com.learningTool.quiz.model;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPointsTransactionVO {

	@Size(max = 20)
	private String transactionId;

	@NotBlank(message = "User Points ID is required")
	@Size(max = 20)
	private String userPointsId;

	@NotNull(message = "Points change value is required")
	private Integer pointsChange;

	@NotBlank(message = "Reason for transaction is required")
	@Size(max = 255)
	private String reason;

	private LocalDateTime createdOn;
}