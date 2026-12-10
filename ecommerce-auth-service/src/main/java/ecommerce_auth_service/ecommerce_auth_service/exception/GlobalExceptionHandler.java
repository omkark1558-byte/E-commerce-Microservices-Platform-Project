package ecommerce_auth_service.ecommerce_auth_service.exception;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	// 409 (username already taken), 401 (invalid login) jaise jaan-boojhkar diye gaye errors
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, String>> handleStatus(ResponseStatusException ex) {
		return ResponseEntity.status(ex.getStatusCode()).body(Map.of("message", String.valueOf(ex.getReason())));
	}

	// 400: validation (username/password format)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
		String msg = ex.getBindingResult().getFieldErrors().stream()
				.map(e -> e.getField() + ": " + e.getDefaultMessage()).findFirst().orElse("Invalid request");
		return ResponseEntity.badRequest().body(Map.of("message", msg));
	}

	// 400: JSON galat format
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, String>> handleUnreadable(HttpMessageNotReadableException ex) {
		return ResponseEntity.badRequest().body(Map.of("message", "Invalid request body"));
	}

	// 500: koi bhi anjaan error. Asli wajah log mein aur response mein dikhegi (development ke liye)
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, String>> handleAny(RuntimeException ex) {
		log.error("Auth-service error", ex);
		Throwable root = ex;
		while (root.getCause() != null && root.getCause() != root) {
			root = root.getCause();
		}
		return ResponseEntity.status(500)
				.body(Map.of("message", root.getClass().getSimpleName() + ": " + root.getMessage()));
	}
}
