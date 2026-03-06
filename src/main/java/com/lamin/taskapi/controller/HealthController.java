package com.lamin.taskapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Esta clase es un controlador web que maneja peticiones HTTP.
@RestController
public class HealthController {

    @GetMapping("/api/health") // Cuando llegue una petición HTTP GET a /api/health ejecuta este método
    public String health() {
        return "OK";
    }
}