package com.TechPulse.Wallet.Utility;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService
{
    private  final String SecretKey="mySecretKeyForTechPulseAssignment12345678901234567890";

    public String generateToken(String email){
        return Jwts.builder()
        .setSubject(email)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 24))
        .signWith(getSignKey(),SignatureAlgorithm.HS256)
        .compact();
        
    }
    public Key getSignKey(){
        return Keys.hmacShaKeyFor(SecretKey.getBytes(StandardCharsets.UTF_8));
    }

    private Claims extractClaims(String token)
    {
        return Jwts.parserBuilder()
        .setSigningKey(getSignKey())
        .build()
        .parseClaimsJws(token)
        .getBody();    
    }

    public String extractUsername(String token){
        return extractClaims(token).getSubject();
    }

    public boolean isTokenValid(String token,String email)
    {
        String username=extractUsername(token);
        return username.equals(email) && !isTokenExpired(token);
    }
    
    public boolean isTokenExpired(String token){
        return extractClaims(token)
        .getExpiration()
        .before(new Date());
    }

}
