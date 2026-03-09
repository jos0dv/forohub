package com.forohub.forohub.service;

import org.springframework.stereotype.Service;

@Service
public class TokenService {
    public String generarToken(String email) {
        // Implementación JWT
        return "";
    }

    public boolean validarToken(String token) {
        return true;
    }

    public String obtenerEmail(String token) {
        return "";
    }
}
