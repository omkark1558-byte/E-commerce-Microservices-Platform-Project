package ecommerce_auth_service.ecommerce_auth_service.controller;

import ecommerce_auth_service.ecommerce_auth_service.dto.AuthResponse;
import ecommerce_auth_service.ecommerce_auth_service.dto.LoginRequest;
import ecommerce_auth_service.ecommerce_auth_service.dto.RegisterRequest;
import ecommerce_auth_service.ecommerce_auth_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService service;

	public AuthController(AuthService service) {
		this.service = service;
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
		return ResponseEntity.status(201).body(service.register(req));
	}

	@PostMapping("/login")
	public AuthResponse login(@Valid @RequestBody LoginRequest req) {
		return service.login(req);
	}

	@GetMapping("/me")
	public Map<String, String> me(Authentication auth) {
		return Map.of("username", auth.getName());
	}
}