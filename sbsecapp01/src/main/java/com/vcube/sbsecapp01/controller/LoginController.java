package com.vcube.sbsecapp01.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.sbsecapp01.model.User;
import com.vcube.sbsecapp01.security.JwtUtil;

@RestController
@RequestMapping("/api")
public class LoginController {
	
	@PostMapping("/login")
	String login(@RequestBody User user) {
		if (user.getUsername().equalsIgnoreCase("Srikanth") && user.getPassword().equals("Java@123")) {
			System.out.println("Successfully  Logged in..");
			String token = JwtUtil.generateToken(user.getUsername());
			return token;
		} else {
			return "Invalid Credentials";
		}
	}


}
