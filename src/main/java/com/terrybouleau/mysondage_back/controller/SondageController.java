package com.terrybouleau.mysondage_back.controller;

import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.service.SondageService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sondages")
public class SondageController {
    private final SondageService service;

    public SondageController(SondageService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sondage> getSondages() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Sondage> getById(@PathVariable Long id) {
        return service.findById(id);

    }

    @PostMapping
    public Sondage create(@Valid @RequestBody Sondage sondage) {
        return service.create(sondage);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody Sondage sondage) {
        service.update(sondage);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(service.findById(id).get());
    }

    @PutMapping("/{id}/questions")
    public void assignQuestions(@PathVariable Long id, @RequestBody List<Long> questionIds) {
        service.assignQuestion(id, questionIds);
    }

    @PutMapping("/{id}/users")
    public void assignUsers(@PathVariable Long id, @RequestBody List<Long> userIds) {
        service.assignUsers(id, userIds);
    }

    @GetMapping("/me")
    public List<Sondage> getMySondages(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return service.findByAssignedUser(user.getEmail());
    }

}
