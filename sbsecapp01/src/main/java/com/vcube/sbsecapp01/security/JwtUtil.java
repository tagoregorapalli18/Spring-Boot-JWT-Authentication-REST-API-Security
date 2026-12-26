package com.vcube.sbsecapp01.security;

import java.util.Date;

import javax.crypto.SecretKey;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Jwts;

public class JwtUtil {
	
	private static final String SECRET_KEY_Text = "srikanthsrikanthsrikanthsrikanth";
	static SecretKey secretKey = Keys.hmacShaKeyFor(SECRET_KEY_Text.getBytes());
	
	
	public static boolean validateToken(String token) {
		try {
			Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
			return true;
		} catch (Exception e) {
			return false;
		}
	}




	public static String generateToken(String username) {
		long expTime = System.currentTimeMillis() + (1000 * 60 * 1);// 1 min
		return Jwts.builder().subject(username).expiration(new Date(expTime)).signWith(secretKey).compact();
	}
}

    


