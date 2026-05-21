package com.terrybouleau.mysondage_back.repository;

import com.terrybouleau.mysondage_back.model.Response;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseRepository extends JpaRepository<Response, Long> {
}
