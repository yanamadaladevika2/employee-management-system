
package com.employee.management.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final long expiration;

    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiration) {

        this.secretKey = Keys.hmacShaKeyFor(
                secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));

        this.expiration = expiration;
    }

    public String generateToken(String username) {

        Date now = new Date();

        Date expiryDate = new Date(
                now.getTime() + expiration);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(secretKey)
                .compact();
    }
    

	public String extractUsername(String token) {
	
	    return Jwts.parser()
	            .verifyWith(secretKey)
	            .build()
	            .parseSignedClaims(token)
	            .getPayload()
	            .getSubject();
	}
	

		public boolean isTokenValid(String token, String username) {
		
		    try {
		        String extractedUsername = extractUsername(token);
		
		        return extractedUsername.equals(username)
		                && !isTokenExpired(token);
		
		    } catch (Exception e) {
		        return false;
		    }
		}

	
	public boolean isTokenExpired(String token) {
	
	    try {
	        Date expirationDate = Jwts.parser()
	                .verifyWith(secretKey)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload()
	                .getExpiration();
	
	        return expirationDate.before(new Date());
	
	    } catch (Exception e) {
	        return true;
	    }
	}

	    
}
