package com.example.lessonsservice.service;

import com.example.lessonsservice.model.Lesson;
import com.example.lessonsservice.repository.LessonRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;

    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public Flux<Lesson> findAll() {
        return lessonRepository.findAll();
    }

    public Mono<Lesson> findById(Long id) {
        return lessonRepository.findById(id);
    }

    public Mono<Lesson> save(Lesson lesson) {
        return lessonRepository.save(lesson);
    }

    public Mono<Lesson> update(Long id, Lesson lesson) {
        return lessonRepository.findById(id)
                .flatMap(existing -> {
                    Lesson updated = new Lesson(
                            id,
                            lesson.subject(),
                            lesson.studentId(),
                            lesson.teacherName(),
                            lesson.startTime(),
                            lesson.endTime()
                    );
                    return lessonRepository.save(updated);
                });
    }

    public Mono<Void> deleteById(Long id) {
        return lessonRepository.deleteById(id);
    }
}
