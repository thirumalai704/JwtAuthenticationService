package com.dev.jwt.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;



@Component
public class JwtUtil {
	
	// generate token
	
	// is valid token
	
	// extract user name
	
	//  get key
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private String expiration;
	
	public SecretKey getKey() {
		return Keys.hmacShaKeyFor(secret.getBytes());
	}
	

	
	 public String generateToken(String email) {
	        return Jwts.builder()
	                .setSubject(email)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(expiration)))
	                .signWith(getKey())
	                .compact();
	    }
	
	
	 public String extractUsername(String token) {

	        return Jwts.parserBuilder()
	        		.setSigningKey(getKey())
	        		.build()
	        		.parseClaimsJws(token)
	        		.getBody()
	        		.getSubject();
	    }
	 

	 public boolean isTokenValid(String token) {
	        try {
	            Jwts.parserBuilder()
	                    .setSigningKey(getKey())
	                    .build()
	                    .parseClaimsJws(token);
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	
	

}
