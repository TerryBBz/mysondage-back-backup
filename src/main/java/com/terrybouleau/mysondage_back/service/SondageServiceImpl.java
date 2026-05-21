package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.repository.SondageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SondageServiceImpl implements SondageService {
    private final SondageRepository sondageRepository;
    public SondageServiceImpl(SondageRepository sondageRepository) {
        this.sondageRepository = sondageRepository;
    }

    @Override
    public void create(Sondage sondage) {
        sondageRepository.save(sondage);
    }

    @Override
    public void delete(Sondage sondage) {
        sondageRepository.delete(sondage);
    }

    @Override
    public void update(Sondage sondage) {
        sondageRepository.save(sondage);
    }

    @Override
    public List<Sondage> findAll() {
        return sondageRepository.findAll();
    }

    @Override
    public Optional<Sondage> findById(Long id) {
        return sondageRepository.findById(id);
    }

    @Override
    public List<Sondage> findByCreationDate(LocalDateTime date) {
        return sondageRepository.findByCreationDate(date);
    }
}
