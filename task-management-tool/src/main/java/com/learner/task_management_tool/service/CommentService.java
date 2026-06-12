package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.request.CommentRequest;
import com.learner.task_management_tool.dto.response.CommentResponse;
import com.learner.task_management_tool.exception.ResourceNotFoundException;
import com.learner.task_management_tool.model.Comment;
import com.learner.task_management_tool.model.User;
import com.learner.task_management_tool.repository.CommentRepository;
import com.learner.task_management_tool.repository.ProjectRepository;
import com.learner.task_management_tool.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserService userService;

    @Transactional
    public CommentResponse addCommentToTask(Long taskId, CommentRequest request, Long authorId) {
        User author = userService.findById(authorId);
        var task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", taskId));
        Comment comment = Comment.builder()
                .content(request.getContent())
                .author(author)
                .task(task)
                .build();
        return toResponse(commentRepository.save(comment));
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> getCommentsByTaskId(Long taskId) {
        return commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public CommentResponse addCommentToProject(Long projectId, CommentRequest request, Long authorId) {
        User author = userService.findById(authorId);
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", projectId));
        Comment comment = Comment.builder()
                .content(request.getContent())
                .author(author)
                .project(project)
                .build();
        return toResponse(commentRepository.save(comment));
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> getCommentsByProjectId(Long projectId) {
        return commentRepository.findByProjectIdOrderByCreatedAtAsc(projectId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    private CommentResponse toResponse(Comment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .author(userService.toResponse(comment.getAuthor()))
                .taskId(comment.getTask() != null ? comment.getTask().getId() : null)
                .projectId(comment.getProject() != null ? comment.getProject().getId() : null)
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }
}
