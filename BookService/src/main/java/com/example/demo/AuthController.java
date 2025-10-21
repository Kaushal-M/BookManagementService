package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.LoginRequest;
import com.example.demo.service.JwtService;

@RestController
public class AuthController {
	
	@Autowired
	JwtService jwtService;
	
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest loginRequest)
	{
		if(loginRequest.getUserName().equals("Admin") && loginRequest.getPassword().equals("admin123"))
		{
			return jwtService.generateToken(loginRequest.getUserName(), "ADMIN");
		}
		else
		{
			return jwtService.generateToken(loginRequest.getUserName(), "USER");
		}
	}

}
