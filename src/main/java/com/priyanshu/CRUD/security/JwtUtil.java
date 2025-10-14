package com.priyanshu.CRUD.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

        private final String secretKey="priyashu123";
        private final long expiryTime=1000*60*60;


        public String generateToken(String username){
                return Jwts.builder()
                        .setSubject(username)
                        .setIssuedAt(new Date())
                        .setExpiration(new Date(System.currentTimeMillis()+expiryTime))
                        .signWith(SignatureAlgorithm.HS256,secretKey)
                        .compact();
        }
        public String extractUsername(String token){
                return Jwts.parser().setSigningKey(secretKey)
                        .parseClaimsJws(token)
                        .getBody()
                        .getSubject();
        }
        public boolean isTokenExpired(String token){
                return Jwts.parser().setSigningKey(secretKey)
                        .parseClaimsJws(token)
                        .getBody()
                        .getExpiration()
                        .before(new Date());
        }
        public boolean validateToken(String token, String username){
                return extractUsername(token).equals(username)&& !isTokenExpired(token);
        }
}
