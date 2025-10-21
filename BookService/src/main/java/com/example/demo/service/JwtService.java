package com.example.demo.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

	private final SecretKey key=Keys.hmacShaKeyFor(
			"KAUSHALMADUPALLISECRETKEYFORJWTAUTH2025".getBytes());
	
	public String generateToken(String username,String role)
	{
		return Jwts.builder()
				.subject(username)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(key)
				.compact();
	}
	
	private Claims extractAllClaims(String token)
	{
		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public String extractUserName(String token)
	{
		return extractAllClaims(token).getSubject();
	}
	
	public String extractRole(String token)
	{
		return extractAllClaims(token).get("role",String.class);
	}
	
	public boolean validateToken(String token)
	{
		try {
			Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
			return true;
		}catch(Exception e)
		{
			return false;
		}
	}

}
