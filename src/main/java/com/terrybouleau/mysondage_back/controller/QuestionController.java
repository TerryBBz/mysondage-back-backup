package com.terrybouleau.mysondage_back.controller;


import com.terrybouleau.mysondage_back.model.Question;
import com.terrybouleau.mysondage_back.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionService questionService;
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public List<Question> getQuestions() {
        return questionService.findAll();
    }

    @GetMapping("/{id}")
    public Question getQuestion(@PathVariable Long id) {
        return questionService.findById(id);
    }

    @PostMapping
    public void create(@Valid @RequestBody Question question) {
        questionService.create(question);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody Question question) {
        questionService.update(question);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        questionService.delete(questionService.findById(id));
    }
}

