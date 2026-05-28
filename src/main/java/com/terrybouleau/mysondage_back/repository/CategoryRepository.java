package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
