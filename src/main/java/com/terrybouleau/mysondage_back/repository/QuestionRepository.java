package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Category;
import com.terrybouleau.mysondage_back.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCategory(Category category);
}
