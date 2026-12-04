package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.entity.User;
import com.ecommerce.ecommerce_app.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	private final UserRepository userRepository;

	// Constructor Injection (Spring Boot automatically injects UserRepository)
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	// User registration business logic
	public User registerUser(User user) {
		// Check if email already exists in database
		if (userRepository.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email pehle se hi registered hai: " + user.getEmail());
		}

		// Save user if email is unique
		return userRepository.save(user);
	}
}