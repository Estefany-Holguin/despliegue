package com.example.lessonsservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Table("lessons")
public record Lesson(
        @Id Long id,
        String subject,
        Long studentId,
        String teacherName,
        LocalDateTime startTime,
        LocalDateTime endTime
) {}
