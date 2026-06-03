package com.example.exercise.web.response;

import com.example.exercise.persistence.entity.Todo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TodoResponse(
        Integer id,
        String description,
        LocalDate deadline,
        Boolean done,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public TodoResponse(Todo todo) {
        this(
                todo.getId(),
                todo.getDescription(),
                todo.getDeadline(),
                todo.getDone(),
                todo.getCreatedAt(),
                todo.getUpdatedAt()
        );
    }
}
