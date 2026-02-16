package com.example.todo.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class jwtUtil {
    private static final String SECRET =
            "this-is-a-very-secure-secret-key-for-jwt-123456-very-long-key-extra-secure-abcdef";

    private final Key key = Keys.hmacShaKeyFor(
            SECRET.getBytes(StandardCharsets.UTF_8));

    // 🔐 TOKEN GENERATE
    public String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 60 * 60 * 1000)) // 1 hour
                .signWith(key, SignatureAlgorithm.HS256)
                .compact(); // Ye pure token ko string m convert kr deti h
    }

    // 🔍 TOKEN VALIDATE + EMAIL EXTRACT
    public String extractEmail(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token) // ✅ latest correct method
                .getBody()
                .getSubject();
    }
}
