package com.lamin.taskapi.controller;

import com.lamin.taskapi.dto.auth.AuthResponse;
import com.lamin.taskapi.dto.auth.LoginRequest;
import com.lamin.taskapi.dto.auth.RegisterRequest;
import com.lamin.taskapi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }
}