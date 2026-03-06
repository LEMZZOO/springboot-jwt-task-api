package com.lamin.taskapi.service;

import com.lamin.taskapi.dto.auth.AuthResponse;
import com.lamin.taskapi.dto.auth.LoginRequest;
import com.lamin.taskapi.dto.auth.RegisterRequest;
import com.lamin.taskapi.model.User;
import com.lamin.taskapi.repository.UserRepository;
import com.lamin.taskapi.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public AuthResponse register(RegisterRequest req) {
        if (users.existsByUsername(req.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        String hash = encoder.encode(req.password());
        users.save(new User(req.username(), hash));

        String token = jwt.generateToken(req.username());
        return new AuthResponse(token, "Bearer");
    }

    public AuthResponse login(LoginRequest req) {
        User user = users.findByUsername(req.username())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(req.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwt.generateToken(user.getUsername());
        return new AuthResponse(token, "Bearer");
    }
}