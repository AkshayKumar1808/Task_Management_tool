package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.request.RegisterRequest;
import com.learner.task_management_tool.dto.request.RoleAssignRequest;
import com.learner.task_management_tool.dto.response.UserResponse;
import com.learner.task_management_tool.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,
                                                   @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @PostMapping("/{id}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> assignRole(@PathVariable Long id,
                                                   @Valid @RequestBody RoleAssignRequest request) {
        return ResponseEntity.ok(userService.assignRole(id, request));
    }
}
