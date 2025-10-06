package com.angiek.banking.controller;

import com.angiek.banking.security.JwtUtil;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtUtil jwt;
    public AuthController(JwtUtil jwt){ this.jwt = jwt; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        if ("admin".equals(req.getUsername()) && "admin".equals(req.getPassword())) {
            String token = jwt.generateToken(req.getUsername());
            return ResponseEntity.ok(new TokenResponse(token));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @Data static class LoginRequest { private String username; private String password; }
    @Data static class TokenResponse { private final String token; }
}
