package com.terrybouleau.mysondage_back.controller;

import com.terrybouleau.mysondage_back.dto.AuthResponse;
import com.terrybouleau.mysondage_back.dto.LoginRequest;
import com.terrybouleau.mysondage_back.dto.RegisterRequest;
import com.terrybouleau.mysondage_back.model.Role;
import com.terrybouleau.mysondage_back.model.User;
import com.terrybouleau.mysondage_back.repository.RoleRepository;
import com.terrybouleau.mysondage_back.service.JwtService;
import com.terrybouleau.mysondage_back.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;
    private final UserService userService;
    private final RoleRepository roleRepository;

    public AuthController(JwtService jwtService, UserService userService, RoleRepository roleRepository) {
        this.jwtService = jwtService;
        this.userService = userService;
        this.roleRepository = roleRepository;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        AuthResponse response = new AuthResponse();
        response.setToken("token");
        return response;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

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