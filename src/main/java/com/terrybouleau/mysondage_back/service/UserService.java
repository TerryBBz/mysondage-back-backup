package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    void delete(User user);
    void register(User user);
    void update(User user);
    Optional<User> findByEmail(String email);
    List<User> findAll();
    User findById(Long id);
}
