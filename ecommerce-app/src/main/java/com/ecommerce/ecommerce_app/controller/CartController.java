package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.AddToCartRequestDto;
import com.ecommerce.ecommerce_app.dto.CartResponseDto;
import com.ecommerce.ecommerce_app.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

	private final CartService cartService;

	// Constructor Injection (Industry Standard)
	public CartController(CartService cartService) {
		this.cartService = cartService;
	}

	// 1. Add Item to Cart API (POST: /api/v1/cart/user/{userId})
	@PostMapping("/user/{userId}")
	public ResponseEntity<CartResponseDto> addToCart(@PathVariable Long userId,
			@Valid @RequestBody AddToCartRequestDto requestDto) {

		CartResponseDto cartResponse = cartService.addToCart(userId, requestDto);
		return new ResponseEntity<>(cartResponse, HttpStatus.OK);
	}

	// 2. Get Cart By User ID API (GET: /api/v1/cart/user/{userId})
	@GetMapping("/user/{userId}")
	public ResponseEntity<CartResponseDto> getCartByUserId(@PathVariable Long userId) {
		CartResponseDto cartResponse = cartService.getCartByUserId(userId);
		return new ResponseEntity<>(cartResponse, HttpStatus.OK);
	}
}