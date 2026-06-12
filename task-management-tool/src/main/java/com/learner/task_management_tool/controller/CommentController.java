package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.request.CommentRequest;
import com.learner.task_management_tool.dto.response.CommentResponse;
import com.learner.task_management_tool.security.UserDetailsImpl;
import com.learner.task_management_tool.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/task/{taskId}")
    public ResponseEntity<CommentResponse> addCommentToTask(@PathVariable Long taskId,
                                                            @Valid @RequestBody CommentRequest request,
                                                            @AuthenticationPrincipal UserDetailsImpl currentUser) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(commentService.addCommentToTask(taskId, request, currentUser.getId()));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<CommentResponse>> getCommentsByTaskId(@PathVariable Long taskId) {
        return ResponseEntity.ok(commentService.getCommentsByTaskId(taskId));
    }

    @PostMapping("/project/{projectId}")
    public ResponseEntity<CommentResponse> addCommentToProject(@PathVariable Long projectId,
                                                               @Valid @RequestBody CommentRequest request,
                                                               @AuthenticationPrincipal UserDetailsImpl currentUser) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(commentService.addCommentToProject(projectId, request, currentUser.getId()));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CommentResponse>> getCommentsByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(commentService.getCommentsByProjectId(projectId));
    }
}
