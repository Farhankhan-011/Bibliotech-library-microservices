package com.klu.springmvc.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

    // Secret key
    private final String key =
            "dfygfygvidkjvhruiyfervuoefviheruireghigh";

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(key.getBytes());
    }

    // Generate JWT
    public String generateJWT(Map<String, String> u1, String role, Integer id) {

        SecretKey skey = getSecretKey();

        Map<String, String> claim = new HashMap<>();

        claim.put("un", u1.get("username"));
        claim.put("role", role);
        claim.put("id", id.toString());

        return Jwts.builder()
                .claims(claim)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(skey)
                .compact();
    }

    // Validate JWT
    public Map<String, String> validateJWT(String token) throws Exception {

        SecretKey skey = getSecretKey();

        Claims claim = Jwts.parser()
                .verifyWith(skey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        if (claim == null ||
                claim.getExpiration() == null ||
                claim.getExpiration().before(new Date())) {

            throw new Exception("Token Invalid!");
        }

        Map<String, String> parsedJWT = new HashMap<>();

        parsedJWT.put("username", claim.get("un", String.class));
        parsedJWT.put("role", claim.get("role", String.class));
        parsedJWT.put("id", claim.get("id", String.class));

        return parsedJWT;
    }
}