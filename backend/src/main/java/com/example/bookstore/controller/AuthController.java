package com.example.bookstore.controller;

import com.example.bookstore.dto.*;
import com.example.bookstore.model.User;
import com.example.bookstore.service.JwtService;
import com.example.bookstore.service.UserService;
import com.example.bookstore.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        if (userRepository.findByUsername(req.username()).isPresent())
            return ResponseEntity.badRequest().body("Username exists");
        User u = userService.register(req.username(), req.password(), req.email(), false);
        String token = jwtService.generate(u.getUsername(), Map.of("roles", u.getRoles()));
        return ResponseEntity.ok(new JwtResponse(token, u.getUsername(), "USER"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        var u = userRepository.findByUsername(req.username()).orElse(null);
        if (u==null || !passwordEncoder.matches(req.password(), u.getPassword()))
            return ResponseEntity.status(401).body("Invalid credentials");
        String token = jwtService.generate(u.getUsername(), Map.of("roles", u.getRoles()));
        String role = u.getRoles().stream().anyMatch(r -> r.name().equals("ADMIN")) ? "ADMIN" : "USER";
        return ResponseEntity.ok(new JwtResponse(token, u.getUsername(), role));
    }
}
