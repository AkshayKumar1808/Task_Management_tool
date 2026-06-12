package com.learner.task_management_tool.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RoleAssignRequest {

    @NotBlank(message = "Role name is required")
    private String roleName;
}
