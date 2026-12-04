package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.JwtResponseDto;
import com.ecommerce.ecommerce_app.dto.LoginRequestDto;
import com.ecommerce.ecommerce_app.dto.RegisterRequestDto;
import com.ecommerce.ecommerce_app.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	// Register Endpoint: POST /api/v1/auth/register
	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDto requestDto) {
		String response = authService.registerUser(requestDto);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// Login Endpoint: POST /api/v1/auth/login
	@PostMapping("/login")
	public ResponseEntity<JwtResponseDto> login(@Valid @RequestBody LoginRequestDto requestDto) {
		JwtResponseDto response = authService.loginUser(requestDto);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}