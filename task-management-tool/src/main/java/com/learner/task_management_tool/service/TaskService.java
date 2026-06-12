package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.request.TaskRequest;
import com.learner.task_management_tool.dto.response.TaskResponse;
import com.learner.task_management_tool.exception.ResourceNotFoundException;
import com.learner.task_management_tool.model.Project;
import com.learner.task_management_tool.model.Task;
import com.learner.task_management_tool.model.User;
import com.learner.task_management_tool.model.enums.TaskPriority;
import com.learner.task_management_tool.model.enums.TaskStatus;
import com.learner.task_management_tool.repository.ProjectRepository;
import com.learner.task_management_tool.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserService userService;

    @Transactional
    public TaskResponse createTask(TaskRequest request, Long createdById) {
        User createdBy = userService.findById(createdById);
        User assignee = request.getAssigneeId() != null ? userService.findById(request.getAssigneeId()) : null;
        Project project = request.getProjectId() != null
                ? projectRepository.findById(request.getProjectId())
                        .orElseThrow(() -> new ResourceNotFoundException("Project", request.getProjectId()))
                : null;

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.TODO)
                .priority(request.getPriority() != null ? request.getPriority() : TaskPriority.MEDIUM)
                .dueDate(request.getDueDate())
                .assignee(assignee)
                .project(project)
                .createdBy(createdBy)
                .build();

        return toResponse(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id) {
        return toResponse(findById(id));
    }

    @Transactional
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = findById(id);
        task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());
        if (request.getAssigneeId() != null) task.setAssignee(userService.findById(request.getAssigneeId()));
        if (request.getProjectId() != null) {
            task.setProject(projectRepository.findById(request.getProjectId())
                    .orElseThrow(() -> new ResourceNotFoundException("Project", request.getProjectId())));
        }
        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public void deleteTask(Long id) {
        taskRepository.delete(findById(id));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByUserId(Long userId) {
        return taskRepository.findByAssigneeId(userId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));
    }

    public TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .assignee(task.getAssignee() != null ? userService.toResponse(task.getAssignee()) : null)
                .projectId(task.getProject() != null ? task.getProject().getId() : null)
                .projectName(task.getProject() != null ? task.getProject().getName() : null)
                .createdBy(userService.toResponse(task.getCreatedBy()))
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
