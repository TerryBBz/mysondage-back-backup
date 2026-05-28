package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
