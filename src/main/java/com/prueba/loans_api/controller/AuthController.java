package com.prueba.loans_api.controller;

import com.prueba.loans_api.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // ✅ Campo final para inyectar el JwtUtil
    private final JwtUtil jwtUtil;

    // ✅ Constructor para inyección de dependencia
    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        System.out.println("Usuario recibido: " + loginRequest.username());
        System.out.println("Clave recibida: " + loginRequest.password());

        if ("admin".equals(loginRequest.username()) && "1234".equals(loginRequest.password())) {
            String token = jwtUtil.generateToken(loginRequest.username());
            return ResponseEntity.ok(new TokenResponse(token));
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }

    // ✅ Records para request y response
    record LoginRequest(String username, String password) {}
    record TokenResponse(String token) {}
}
