package com.learner.task_management_tool.controller;

import com.learner.task_management_tool.dto.response.KanbanBoardResponse;
import com.learner.task_management_tool.dto.response.TaskResponse;
import com.learner.task_management_tool.model.enums.TaskStatus;
import com.learner.task_management_tool.service.KanbanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kanban")
@RequiredArgsConstructor
public class KanbanController {

    private final KanbanService kanbanService;

    @GetMapping("/project/{projectId}")
    public ResponseEntity<KanbanBoardResponse> getKanbanBoard(@PathVariable Long projectId) {
        return ResponseEntity.ok(kanbanService.getKanbanBoard(projectId));
    }

    @PutMapping("/tasks/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long taskId,
                                                         @RequestParam TaskStatus status) {
        return ResponseEntity.ok(kanbanService.updateTaskStatus(taskId, status));
    }
}
