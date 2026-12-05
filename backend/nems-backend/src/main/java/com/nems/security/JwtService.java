package com.nems.security;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final SecretKey secretKey;
	private final long expirationMs;
	public JwtService(
			@Value("${app.jwt.secret}") String secret, 
			@Value("${app.jwt.expiration-ms}") long expirationMs) {
		
		this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
		this.expirationMs = expirationMs;
	}
	
	public String generateTokens(UserDetails userDetails) {
		Date currentDate = new Date();
		Date expirationDate = new Date(currentDate.getTime()+expirationMs);
		return Jwts.builder()
				.subject(userDetails.getUsername())
				.issuedAt(currentDate)
				.expiration(expirationDate)
				.signWith(secretKey)
				.compact();		
	}
	
	public String extractUserName(String token) {
		return extractAllClaims(token).getSubject();		
	}
	public LocalDateTime expirationDateOfToken(String token) {
		Date expirationDate = extractAllClaims(token).getExpiration();
		return expirationDate.toInstant().atZone(ZoneId.of("Asia/Kolkata")).toLocalDateTime();
	}
	private Claims extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public boolean isTokenValid(String token,UserDetails userDetails) {
		try {
			String userName = extractUserName(token);
			return userName.equals(userDetails.getUsername()) 
					&& extractAllClaims(token).getExpiration().after(new Date());
		}catch(io.jsonwebtoken.JwtException |
                IllegalArgumentException ex) {
			return false;
		}
	}
	
}
