package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Question;

import java.util.List;

public interface QuestionService {
    void create(Question question);
    void delete(Question question);
    void update(Question question);
    Question findById(Long id);
    List<Question> findAll();
}