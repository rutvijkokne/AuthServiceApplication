package com.market.auth.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET="authservicesecretkeyauthservicesecretkey123";

    private static final long EXPIRATION=1000 * 60 * 60; // 1 hour

    private final Key key= Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username){
        long now=System.currentTimeMillis();
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}
