package com.example.lessonsservice.repository;

import com.example.lessonsservice.model.Lesson;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface LessonRepository extends ReactiveCrudRepository<Lesson, Long> {
    Flux<Lesson> findAllByStudentId(Long studentId);
}
