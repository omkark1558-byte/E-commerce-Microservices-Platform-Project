package ecommerce_auth_service.ecommerce_auth_service.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ecommerce_auth_service.ecommerce_auth_service.dto.AuthResponse;
import ecommerce_auth_service.ecommerce_auth_service.dto.LoginRequest;
import ecommerce_auth_service.ecommerce_auth_service.dto.RegisterRequest;
import ecommerce_auth_service.ecommerce_auth_service.entity.User;
import ecommerce_auth_service.ecommerce_auth_service.repository.UserRepository;
import ecommerce_auth_service.ecommerce_auth_service.security.JwtUtil;

@Service
public class AuthService {

	private final UserRepository repo;
	private final PasswordEncoder encoder;
	private final JwtUtil jwtUtil;

	public AuthService(UserRepository repo, PasswordEncoder encoder, JwtUtil jwtUtil) {
		this.repo = repo;
		this.encoder = encoder;
		this.jwtUtil = jwtUtil;
	}

	public AuthResponse register(RegisterRequest req) {
		String username = req.username().trim();
		if (repo.existsByUsername(username)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
		}
		User u = new User();
		u.setFullName(req.fullName().trim());
		u.setUsername(username);
		u.setPassword(encoder.encode(req.password())); // hash store hota hai
		repo.save(u);
		return new AuthResponse(jwtUtil.generate(u.getUsername(), u.getRole()), u.getFullName(), u.getUsername());
	}

	public AuthResponse login(LoginRequest req) {
		String username = req.username().trim();
		User u = repo.findByUsername(username).filter(x -> encoder.matches(req.password(), x.getPassword()))
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));
		return new AuthResponse(jwtUtil.generate(u.getUsername(), u.getRole()), u.getFullName(), u.getUsername());
	}
}