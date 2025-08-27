package com.example.bookstore.dto;

public record LoginRequest(String username, String password) {}
public record RegisterRequest(String username, String password, String email) {}
public record JwtResponse(String token, String username, String role) {}
