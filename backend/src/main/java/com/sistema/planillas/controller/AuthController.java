package com.sistema.planillas.controller;

import com.sistema.planillas.dto.LoginRequest;
import com.sistema.planillas.dto.LoginResponse;
import com.sistema.planillas.security.JwtUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PostConstruct;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    private final Map<String, DemoUser> demoUsers = new HashMap<>();

    @PostConstruct
    public void initDemoUsers() {
        demoUsers.put("admin", new DemoUser(
                "admin",
                passwordEncoder.encode("admin123"),
                "ADMIN",
                "Carlos Mendoza (Administrador General)"
        ));
        demoUsers.put("rrhh", new DemoUser(
                "rrhh",
                passwordEncoder.encode("rrhh123"),
                "RRHH",
                "Patricia Vargas (Especialista de Planillas)"
        ));
        demoUsers.put("supervisor", new DemoUser(
                "supervisor",
                passwordEncoder.encode("super123"),
                "SUPERVISOR",
                "Luis Quispe (Supervisor de Operaciones)"
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        DemoUser user = demoUsers.get(request.getUsername().trim().toLowerCase());

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", 401);
            error.put("error", "Unauthorized");
            error.put("message", "Credenciales inválidas");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        LoginResponse response = LoginResponse.builder()
                .token(token)
                .type("Bearer")
                .username(user.getUsername())
                .role(user.getRole())
                .nombreCompleto(user.getNombreCompleto())
                .build();

        return ResponseEntity.ok(response);
    }

    @Getter
    @AllArgsConstructor
    private static class DemoUser {
        private final String username;
        private final String passwordHash;
        private final String role;
        private final String nombreCompleto;
    }
}
