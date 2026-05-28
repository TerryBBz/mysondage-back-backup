package com.terrybouleau.mysondage_back.controller;

import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    @GetMapping("/me")
    public User getMe(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return userService.findById(user.getId());
    }

    @PutMapping("/me")
    public void updateMe(@Valid @RequestBody User body, Authentication authentication) {
        User current = (User) authentication.getPrincipal();
        body.setId(current.getId());
        if (body.getPassword() == null || body.getPassword().isBlank()) {
            User existing = userService.findById(current.getId());
            body.setPassword(existing.getPassword());
        } else {
            body.setPassword(passwordEncoder.encode(body.getPassword()));
        }
        userService.update(body);
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.findById(id);
    }
    

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody User user) {
        userService.update(user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(userService.findById(id));
    }
}
