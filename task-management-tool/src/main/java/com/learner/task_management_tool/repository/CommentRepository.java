package com.learner.task_management_tool.repository;

import com.learner.task_management_tool.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTaskIdOrderByCreatedAtAsc(Long taskId);
    List<Comment> findByProjectIdOrderByCreatedAtAsc(Long projectId);
}
