package com.dmitrymishakov.task_engine.service;

import com.dmitrymishakov.task_engine.domain.Task;
import com.dmitrymishakov.task_engine.domain.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InMemoryTaskService implements TaskService {

    private final AtomicLong idGenerator = new AtomicLong(1);
    private final ConcurrentMap<Long, Task> storage = new ConcurrentHashMap<>();

    @Override
    public Task createTask(String text) {
        Long id = idGenerator.getAndIncrement();
        Task task = Task.builder()
                .id(id)
                .userId(1L)
                .text(text)
                .status(TaskStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();
        storage.put(id, task);
        return task;
    }

    @Override
    public List<Task> getTodayTasks() {
        LocalDate today = LocalDate.now();
        List<Task> result = new ArrayList<>();
        for (Task task : storage.values()) {
            if (task.getCreatedAt() != null
                    && task.getCreatedAt().toLocalDate().isEqual(today)
                    && task.getStatus() == TaskStatus.ACTIVE) {
                result.add(task);
            }
        }
        return result;
    }

    @Override
    public Optional<Task> completeTask(Long id) {
        Task existing = storage.get(id);
        if (existing == null) {
            return Optional.empty();
        }
        Task updated = Task.builder()
                .id(existing.getId())
                .userId(existing.getUserId())
                .text(existing.getText())
                .status(TaskStatus.COMPLETED)
                .createdAt(existing.getCreatedAt())
                .deadlineAt(existing.getDeadlineAt())
                .completedAt(LocalDateTime.now())
                .build();
        storage.put(id, updated);
        return Optional.of(updated);
    }
}
