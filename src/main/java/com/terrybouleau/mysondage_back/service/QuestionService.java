package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Category;
import com.terrybouleau.mysondage_back.model.Question;
import com.terrybouleau.mysondage_back.repository.QuestionRepository;

import java.util.List;

public interface QuestionService {
    void create(Question question);
    void delete(Question question);
    void update(Question question);
    Question findById(Long id);
    List<Question> findAll();
    List<Question> findByCategory(Category category);
}