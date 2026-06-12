package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.response.AnalyticsResponse;
import com.learner.task_management_tool.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/tasks/completion")
    public ResponseEntity<AnalyticsResponse> getTaskCompletionStats() {
        return ResponseEntity.ok(analyticsService.getTaskCompletionStats());
    }

    @GetMapping("/users/{userId}/performance")
    public ResponseEntity<AnalyticsResponse> getUserPerformance(@PathVariable Long userId) {
        return ResponseEntity.ok(analyticsService.getUserPerformance(userId));
    }

    @GetMapping("/projects/{projectId}/progress")
    public ResponseEntity<AnalyticsResponse> getProjectProgress(@PathVariable Long projectId) {
        return ResponseEntity.ok(analyticsService.getProjectProgress(projectId));
    }
}
