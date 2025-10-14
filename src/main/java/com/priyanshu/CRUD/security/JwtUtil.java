package com.priyanshu.CRUD.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

        private final String secretKey = "yourSuperSecretKeyWhichShouldBeAtLeast32CharactersLong";
        private final long expiryTime = 1000 * 60 * 60; // 1 hour

        private Key getSigningKey() {
                return Keys.hmacShaKeyFor(secretKey.getBytes());
        }

        public String generateToken(String username) {
                return Jwts.builder()
                        .setSubject(username)
                        .setIssuedAt(new Date())
                        .setExpiration(new Date(System.currentTimeMillis() + expiryTime))
                        .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                        .compact();
        }

        public String extractUsername(String token) {
                return Jwts.parserBuilder()
                        .setSigningKey(getSigningKey())
                        .build()
                        .parseClaimsJws(token)
                        .getBody()
                        .getSubject();
        }

        public boolean isTokenExpired(String token) {
                return Jwts.parserBuilder()
                        .setSigningKey(getSigningKey())
                        .build()
                        .parseClaimsJws(token)
                        .getBody()
                        .getExpiration()
                        .before(new Date());
        }

        public boolean validateToken(String token, String username) {
                return extractUsername(token).equals(username) && !isTokenExpired(token);
        }
}
