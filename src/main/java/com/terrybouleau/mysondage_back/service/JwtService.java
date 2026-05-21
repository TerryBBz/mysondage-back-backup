package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.User;

import java.util.Date;

public interface JwtService {
    String generateToken(User user);
    String extractEmail(String token);
    Boolean isTokenValid(String token, User user);
    Date extractExpiration(String token);
}
