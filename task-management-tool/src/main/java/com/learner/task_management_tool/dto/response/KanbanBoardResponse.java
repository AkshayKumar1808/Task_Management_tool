package com.learner.task_management_tool.dto.response;

import com.learner.task_management_tool.model.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KanbanBoardResponse {
    private Long projectId;
    private String projectName;
    private Map<TaskStatus, List<TaskResponse>> columns;
}
