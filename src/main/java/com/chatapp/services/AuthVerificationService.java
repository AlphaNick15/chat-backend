package com.chatapp.services;

import com.chatapp.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthVerificationService {
    @Autowired
    private JwtUtil jwtUtil;

    public boolean verifyToken(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        return jwtUtil.isTokenValid(token);
    }

    public String extractUsername(String token) {
        if (!verifyToken(token)) {
            return null;
        }
        return jwtUtil.extractUsername(token);
    }
}
