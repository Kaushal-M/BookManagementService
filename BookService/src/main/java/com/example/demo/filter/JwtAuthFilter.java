package com.example.demo.filter;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

	@Autowired
	JwtService jwtService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request,
	HttpServletResponse response,
	FilterChain filterChain) throws ServletException, IOException {
		
		// Step 1: Get Authorization header
		String authHeader = request.getHeader("Authorization");

		// Step 2: Check if token exists
		if (authHeader != null && authHeader.startsWith("Bearer ")) {

		// Step 3: Extract token (remove "Bearer ")
		String token = authHeader.substring(7);

		// Step 4: Validate token
		if (jwtService.validateToken(token)) {

		// Step 5: Get username from token
		String username = jwtService.extractUserName(token);
		String role = jwtService.extractRole(token);

		//step5.1 Create authority with role
		SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);

		// Step 6: Tell Spring Security user is authenticated
		UsernamePasswordAuthenticationToken auth =
		new UsernamePasswordAuthenticationToken(username, null, List.of(authority));
		SecurityContextHolder.getContext().setAuthentication(auth);
		}
		}

		// Step 7: Continue to next filter or controller
		filterChain.doFilter(request, response);

	}
}
