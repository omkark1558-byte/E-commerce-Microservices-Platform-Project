package ecommerce_auth_service.ecommerce_auth_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@NotBlank String fullName,
		@NotBlank @Size(min = 4, max = 50, message = "Username must be 4-50 characters") @Pattern(regexp = "^[A-Za-z0-9_.@+-]+$", message = "Only letters, numbers and _ . @ + - allowed") String username,
		@NotBlank @Size(min = 8, message = "Password minimum 8 characters") String password) {

}
