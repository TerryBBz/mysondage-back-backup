package com.terrybouleau.mysondage_back.controller;

import com.terrybouleau.mysondage_back.dto.AuthResponse;
import com.terrybouleau.mysondage_back.dto.LoginRequest;
import com.terrybouleau.mysondage_back.dto.RegisterRequest;
import com.terrybouleau.mysondage_back.model.Role;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.repository.RoleRepository;
import com.terrybouleau.mysondage_back.service.JwtService;
import com.terrybouleau.mysondage_back.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JwtService jwtService, UserService userService, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        Optional<User> user = userService.findByEmail(request.getEmail());
        if (user.isEmpty() || !passwordEncoder.matches(request.getPassword(), user.get().getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        AuthResponse response = new AuthResponse();
        response.setToken(jwtService.generateToken(user.get()));
        return response;
    }


        @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        User user = new User(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getPassword()
        );
        Role userRole = roleRepository.findByName("USER").orElseThrow();
        user.setRole(userRole);
        userService.register(user);
        AuthResponse response = new AuthResponse();
        response.setToken(jwtService.generateToken(user));

        return response;
    }

}