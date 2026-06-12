package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.response.ProjectResponse;
import com.learner.task_management_tool.dto.response.TaskResponse;
import com.learner.task_management_tool.dto.response.UserResponse;
import com.learner.task_management_tool.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> searchTasks(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchTasks(query));
    }

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectResponse>> searchProjects(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchProjects(query));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> searchUsers(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchUsers(query));
    }
}
