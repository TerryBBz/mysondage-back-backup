package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Sondage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SondageRepository extends JpaRepository<Sondage, Long> {
}
