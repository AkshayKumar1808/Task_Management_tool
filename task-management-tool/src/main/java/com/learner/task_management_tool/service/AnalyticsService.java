package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.response.AnalyticsResponse;
import com.learner.task_management_tool.model.User;
import com.learner.task_management_tool.model.enums.TaskStatus;
import com.learner.task_management_tool.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final TaskRepository taskRepository;
    private final UserService userService;
    private final ProjectService projectService;

    @Transactional(readOnly = true)
    public AnalyticsResponse getTaskCompletionStats() {
        long total = taskRepository.count();
        long completed = taskRepository.findAll().stream()
                .filter(t -> t.getStatus() == TaskStatus.DONE).count();
        long inProgress = taskRepository.findAll().stream()
                .filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).count();
        long todo = taskRepository.findAll().stream()
                .filter(t -> t.getStatus() == TaskStatus.TODO).count();
        double rate = total > 0 ? (completed * 100.0 / total) : 0.0;

        return AnalyticsResponse.builder()
                .totalTasks(total)
                .completedTasks(completed)
                .inProgressTasks(inProgress)
                .todoTasks(todo)
                .completionRate(rate)
                .build();
    }

    @Transactional(readOnly = true)
    public AnalyticsResponse getUserPerformance(Long userId) {
        User user = userService.findById(userId);
        long completed = taskRepository.countByAssigneeIdAndStatus(userId, TaskStatus.DONE);
        long inProgress = taskRepository.countByAssigneeIdAndStatus(userId, TaskStatus.IN_PROGRESS);
        long todo = taskRepository.countByAssigneeIdAndStatus(userId, TaskStatus.TODO);
        long total = completed + inProgress + todo;
        double rate = total > 0 ? (completed * 100.0 / total) : 0.0;

        return AnalyticsResponse.builder()
                .contextId(userId)
                .contextName(user.getUsername())
                .totalTasks(total)
                .completedTasks(completed)
                .inProgressTasks(inProgress)
                .todoTasks(todo)
                .completionRate(rate)
                .build();
    }

    @Transactional(readOnly = true)
    public AnalyticsResponse getProjectProgress(Long projectId) {
        var project = projectService.findById(projectId);
        long total = taskRepository.countByProjectId(projectId);
        long completed = taskRepository.countByProjectIdAndStatus(projectId, TaskStatus.DONE);
        long inProgress = taskRepository.countByProjectIdAndStatus(projectId, TaskStatus.IN_PROGRESS);
        long todo = taskRepository.countByProjectIdAndStatus(projectId, TaskStatus.TODO);
        double rate = total > 0 ? (completed * 100.0 / total) : 0.0;

        return AnalyticsResponse.builder()
                .contextId(projectId)
                .contextName(project.getName())
                .totalTasks(total)
                .completedTasks(completed)
                .inProgressTasks(inProgress)
                .todoTasks(todo)
                .completionRate(rate)
                .build();
    }
}
