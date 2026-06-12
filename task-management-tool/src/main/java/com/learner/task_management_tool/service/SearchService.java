package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.response.ProjectResponse;
import com.learner.task_management_tool.dto.response.TaskResponse;
import com.learner.task_management_tool.dto.response.UserResponse;
import com.learner.task_management_tool.repository.ProjectRepository;
import com.learner.task_management_tool.repository.TaskRepository;
import com.learner.task_management_tool.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TaskService taskService;
    private final ProjectService projectService;
    private final UserService userService;

    @Transactional(readOnly = true)
    public List<TaskResponse> searchTasks(String query) {
        return taskRepository.searchByQuery(query).stream()
                .map(taskService::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> searchProjects(String query) {
        return projectRepository.searchByQuery(query).stream()
                .map(projectService::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UserResponse> searchUsers(String query) {
        return userRepository.findByUsernameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        query, query, query, query).stream()
                .map(userService::toResponse).collect(Collectors.toList());
    }
}
