package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Sondage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SondageRepository extends JpaRepository<Sondage, Long> {
    List<Sondage> findByCreationDate(LocalDateTime creationDate);
}
