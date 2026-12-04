package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.JwtResponseDto;
import com.ecommerce.ecommerce_app.dto.LoginRequestDto;
import com.ecommerce.ecommerce_app.dto.RegisterRequestDto;
import com.ecommerce.ecommerce_app.entity.User;
import com.ecommerce.ecommerce_app.repository.UserRepository;
import com.ecommerce.ecommerce_app.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	private final AuthenticationManager authenticationManager;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil,
			AuthenticationManager authenticationManager) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
		this.authenticationManager = authenticationManager;
	}

	// Register User
	public String registerUser(RegisterRequestDto requestDto) {
		if (userRepository.findByEmail(requestDto.getEmail()).isPresent()) {
			throw new RuntimeException("Email is already in use!");
		}

		User user = new User();
		user.setName(requestDto.getName());
		user.setEmail(requestDto.getEmail());
		// Password hashing via BCrypt
		user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
		user.setRole(requestDto.getRole() != null ? requestDto.getRole() : "ROLE_USER");

		userRepository.save(user);
		return "User registered successfully!";
	}

	// Login User & Generate JWT Token
	public JwtResponseDto loginUser(LoginRequestDto requestDto) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(requestDto.getEmail(), requestDto.getPassword()));

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String token = jwtUtil.generateToken(userDetails);

		User user = userRepository.findByEmail(requestDto.getEmail())
				.orElseThrow(() -> new RuntimeException("User not found"));

		return new JwtResponseDto(token, user.getEmail(), user.getRole());
	}
}