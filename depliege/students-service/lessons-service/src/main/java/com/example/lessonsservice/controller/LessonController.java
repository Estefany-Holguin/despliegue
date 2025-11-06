package com.example.lessonsservice.controller;

import com.example.lessonsservice.model.Lesson;
import com.example.lessonsservice.service.LessonService;
import org.springframework.web.bind.annotation.*;
        import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/lessons")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping
    public Flux<Lesson> getAll() {
        return lessonService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Lesson> getById(@PathVariable Long id) {
        return lessonService.findById(id);
    }

    @PostMapping
    public Mono<Lesson> create(@RequestBody Lesson lesson) {
        return lessonService.save(lesson);
    }

    @PutMapping("/{id}")
    public Mono<Lesson> update(@PathVariable Long id, @RequestBody Lesson lesson) {
        return lessonService.update(id, lesson);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return lessonService.deleteById(id);
    }
}
