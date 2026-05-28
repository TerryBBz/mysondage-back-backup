package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Question;
import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.repository.QuestionRepository;
import com.terrybouleau.mysondage_back.repository.SondageRepository;
import com.terrybouleau.mysondage_back.repository.UserRepository;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SondageServiceImpl implements SondageService {
    private final UserRepository userRepository;
    private final SondageRepository sondageRepository;
    private final QuestionRepository questionRepository;
    public SondageServiceImpl(SondageRepository sondageRepository, UserRepository userRepository, QuestionRepository questionRepository1) {
        this.sondageRepository = sondageRepository;
        this.userRepository = userRepository;
        this.questionRepository = questionRepository1;
    }

    @Override
    public Sondage create(Sondage sondage) {
        return sondageRepository.save(sondage);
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
    public void assignQuestion(Long id, List<Long> questionIds) {
        Sondage sondage = sondageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sondage introuvable (id=" + id + ")"));
        sondage.setQuestions(questionRepository.findAllById(questionIds));
        sondageRepository.save(sondage);
    }

    @Override
    public void assignUsers(Long id, List<Long> userIds) {
        Sondage sondage = sondageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sondage introuvable (id=" + id + ")"));
        sondage.setAssignedUsers(userRepository.findAllById(userIds));
        sondageRepository.save(sondage);
    }

    @Override
    public List<Sondage> findAll() {
        return sondageRepository.findAll();
    }

    @Override
    public Optional<Sondage> findById(Long id) {
        return Optional.of(sondageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sondage introuvable (id=" + id + ")")));
    }

    @Override
    public List<Sondage> findByCreationDate(LocalDateTime date) {
        return sondageRepository.findByCreationDate(date);
    }

    @Override
    public List<Sondage> findByAssignedUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return sondageRepository.findByAssignedUsersContaining(user);
    }

}
