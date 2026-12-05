package com.nems.service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.nems.dto.LoginRequest;
import com.nems.dto.LoginResponse;
import com.nems.security.JwtService;

@Service
public class AuthService {

	
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	
	public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
		super();
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}
	
	public LoginResponse login(LoginRequest loginRequest) {

		//Authenticate username and password against the database		
		Authentication authenication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
		
		UserDetails userDetails = (UserDetails)authenication.getPrincipal();
		
		String token = jwtService.generateTokens(userDetails);		
		
		//extract assigned roles
		List<String> roles = userDetails.getAuthorities().stream()
		.map(authority->authority.getAuthority())
		.toList();
		
		LocalDateTime expirationDate = jwtService.expirationDateOfToken(token);
		
		return new LoginResponse(userDetails.getUsername(),token,roles,expirationDate);
		
	}
}
