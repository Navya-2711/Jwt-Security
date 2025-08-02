package com.nec.security;

import java.util.Date;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	
	@Value("${jwt.secret}")
	private String secret;
	
	//generating token using username
	public  String generateToken(String username) {
		
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))//1 hour
				.signWith(SignatureAlgorithm.HS256,secret)
				.compact();
	}
	
	//Extracts username from token
	public String extractUserName(String token) {
		
		return Jwts.parser()
				.setSigningKey(secret)
				.parseClaimsJws(token)
				.getBody()
				.getSubject(); 
	}

	//Validate Token
	public boolean validateToken(String token,String username) {
		return extractUserName(token).equals(username)&& !isTokenExpired(token);
	}
	
	private boolean isTokenExpired(String token) {
		Date expiration=Jwts.parser()
								.setSigningKey(secret)
								.parseClaimsJws(token)
								.getBody()
								.getExpiration();
		return expiration.before(new Date());
	}
}
