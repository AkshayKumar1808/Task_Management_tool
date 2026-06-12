package com.learner.task_management_tool.service;

import com.learner.task_management_tool.dto.request.NotificationRequest;
import com.learner.task_management_tool.dto.response.NotificationResponse;
import com.learner.task_management_tool.model.Notification;
import com.learner.task_management_tool.model.User;
import com.learner.task_management_tool.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserService userService;

    @Transactional
    public NotificationResponse sendNotification(NotificationRequest request) {
        User user = userService.findById(request.getUserId());
        Notification notification = Notification.builder()
                .message(request.getMessage())
                .type(request.getType())
                .user(user)
                .build();
        return toResponse(notificationRepository.save(notification));
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByUserId(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public void markAsRead(Long id) {
        notificationRepository.findById(id).ifPresent(n -> {
            n.setRead(true);
            notificationRepository.save(n);
        });
    }

    public void notifyUser(Long userId, String message, String type) {
        User user = userService.findById(userId);
        notificationRepository.save(Notification.builder()
                .message(message).type(type).user(user).build());
    }

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .message(n.getMessage())
                .type(n.getType())
                .read(n.isRead())
                .userId(n.getUser().getId())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
