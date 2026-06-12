package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.response.KanbanBoardResponse;
import com.learner.task_management_tool.dto.response.TaskResponse;
import com.learner.task_management_tool.model.enums.TaskStatus;
import com.learner.task_management_tool.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KanbanService {

    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    private final TaskService taskService;

    @Transactional(readOnly = true)
    public KanbanBoardResponse getKanbanBoard(Long projectId) {
        var project = projectService.findById(projectId);

        Map<TaskStatus, List<TaskResponse>> columns = new LinkedHashMap<>();
        for (TaskStatus status : Arrays.asList(TaskStatus.TODO, TaskStatus.IN_PROGRESS, TaskStatus.IN_REVIEW, TaskStatus.DONE)) {
            List<TaskResponse> tasks = taskRepository.findByProjectIdAndStatus(projectId, status)
                    .stream().map(taskService::toResponse).collect(Collectors.toList());
            columns.put(status, tasks);
        }

        return KanbanBoardResponse.builder()
                .projectId(projectId)
                .projectName(project.getName())
                .columns(columns)
                .build();
    }

    @Transactional
    public TaskResponse updateTaskStatus(Long taskId, TaskStatus newStatus) {
        var task = taskService.findById(taskId);
        task.setStatus(newStatus);
        taskRepository.save(task);
        return taskService.toResponse(task);
    }
}
