package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.request.LoginRequest;
import com.learner.task_management_tool.dto.request.RegisterRequest;
import com.learner.task_management_tool.dto.response.AuthResponse;
import com.learner.task_management_tool.dto.response.UserResponse;
import com.learner.task_management_tool.model.User;
import com.learner.task_management_tool.security.JwtTokenProvider;
import com.learner.task_management_tool.security.UserDetailsImpl;
import com.learner.task_management_tool.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        String token = tokenProvider.generateToken(auth);
        UserDetailsImpl principal = (UserDetailsImpl) auth.getPrincipal();

        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .userId(principal.getId())
                .username(principal.getUsername())
                .email(principal.getEmail())
                .roles(principal.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority).collect(Collectors.toSet()))
                .build());
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.toResponse(user));
    }
}
