package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Sondage;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SondageService {
    Sondage create(Sondage sondage);
    void delete(Sondage sondage);
    void update(Sondage sondage);
    void assignQuestion(Long id, List<Long>questionIds);
    public void assignUsers(Long id, List<Long> userIds);
    List<Sondage> findAll();
    Optional<Sondage> findById(Long id);
    List<Sondage> findByCreationDate(LocalDateTime date);
    List<Sondage> findByAssignedUser(String name);
}
