package com.dmitrymishakov.task_engine.domain;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Task {

    private Long id;
    private Long userId;
    private String text;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime deadlineAt;
    private LocalDateTime completedAt;
}
