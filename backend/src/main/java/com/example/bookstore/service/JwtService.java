package com.example.bookstore.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {
    private final Key key = Keys.hmacShaKeyFor("change-this-very-long-secret-key-for-jwt-256".getBytes());
    private final long EXP = 1000L * 60 * 60 * 24;

    public String generate(String subject, Map<String, Object> claims){
        return Jwts.builder()
                .setSubject(subject)
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis()+EXP))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> parse(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}
