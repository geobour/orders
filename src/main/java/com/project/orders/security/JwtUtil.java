package com.project.orders.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    private static final Key key =
            Keys.hmacShaKeyFor(
                    "my-super-secret-jwt-key-which-is-long-32chars".getBytes()
            );

    private final TokenBlacklist tokenBlacklist;

    public JwtUtil(TokenBlacklist tokenBlacklist) {
        this.tokenBlacklist = tokenBlacklist;
    }

    public static String generateToken(String username, String role) {
        long expiration = 1000 * 60 * 60;
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new java.util.Date())
                .setExpiration(new java.util.Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    public Claims validateAndCheckBlacklist(String token) {
        if (tokenBlacklist.isBlacklisted(token)) {
            throw new RuntimeException("Token is invalid (logged out)");
        }

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
