package com.util;

import java.util.Date;

import org.hibernate.annotations.Comments;
import org.springframework.stereotype.Component;

import com.Entity.UserEntity;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	 private final String SECRET =
	            "mysecretkeymysecretkeymysecretkey";

	    // Generate Token
	    public String generateToken(String email) {

	        return Jwts.builder()
	                .setSubject(email)
	                .setIssuedAt(new Date())
	                .setExpiration(
	                        new Date(System.currentTimeMillis() + 86400000)
	                )
	                .signWith(
	                        Keys.hmacShaKeyFor(SECRET.getBytes()),
	                        SignatureAlgorithm.HS256
	                )
	                .compact();
	    }

	    // Extract Email
	    public String extractEmail(String token) {

	        return Jwts.parserBuilder()
	                .setSigningKey(SECRET.getBytes())
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getSubject();
	    }

	    // Validate Token
	    public boolean validateToken(String token) {

	        try {

	            Jwts.parserBuilder()
	                    .setSigningKey(SECRET.getBytes())
	                    .build()
	                    .parseClaimsJws(token);

	            return true;

	        } catch (Exception e) {

	            return false;
	        }
	    }
}
