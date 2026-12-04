package com.ecommerce.ecommerce_app.security;

import com.ecommerce.ecommerce_app.entity.User;
import com.ecommerce.ecommerce_app.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final UserRepository userRepository;

	// Constructor Injection
	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// Hamare e-commerce system mein email hi unique username hai
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

		// Spring Security ka User object return karte hain jo email, password aur
		// authorities (roles) leta hai
		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(),
				Collections.emptyList() // Agar roles use karne hain toh unhein yahan convert karke de sakte hain
		);
	}
}