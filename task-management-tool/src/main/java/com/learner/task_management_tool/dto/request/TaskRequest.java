package com.learner.task_management_tool.dto.request;

import com.learner.task_management_tool.model.enums.TaskPriority;
import com.learner.task_management_tool.model.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate dueDate;
    private Long assigneeId;
    private Long projectId;
}
