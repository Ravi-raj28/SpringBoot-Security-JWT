package com.ravi.security.jwt.service;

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
	
	@Value("${jwt.secret}")
	private String jwtSecretKey;
	
	@Value("${jwt.expiration}")
	private Long expirationTime;
	
	//Generate signing key
	private SecretKey getSigningKey() {
		
		/*System.out.println(
			    "JWT secret decoded length: "
			    + Decoders.BASE64.decode(jwtSecretKey).length
			);*/
		
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecretKey));
		
			
	}//method
	
	
	//Generate jWT token
	public String generateToken(UserDetails userDetails) {
		
		Date issuedAt= new Date();
		
		Date tokenExpiration= new Date(issuedAt.getTime() + expirationTime);
		
		
		return Jwts.builder()
				           .subject(userDetails.getUsername())
				           .issuedAt(issuedAt)
				           .expiration(tokenExpiration)
				           .signWith(getSigningKey())
				           .compact();
		
	}//method
	
	
	
	//Extract all claims
	private Claims extractAllClaims(String token) {
		
		return Jwts.parser()
				           .verifyWith(getSigningKey())
				           .build()
				           .parseSignedClaims(token)
				           .getPayload();
		
	}//method
	
	//Extract subject
	public String extractUsername(String token) {
		
		return extractAllClaims(token).getSubject();
	}//method
	
	
	//Token verification
	public boolean isTokenValid(String token, UserDetails userDetails) {

	    final String username = extractUsername(token);

	    return username.equals(userDetails.getUsername());
	}//method

}//class
