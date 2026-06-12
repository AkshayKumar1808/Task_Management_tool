package com.learner.task_management_tool.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {

    @NotBlank(message = "Message is required")
    private String message;

    private String type;

    @NotNull(message = "User ID is required")
    private Long userId;
}
