package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.OrderResponseDto;
import com.ecommerce.ecommerce_app.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

	private final OrderService orderService;

	// Constructor Injection (Industry Standard)
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// 1. Place Order API (POST: /api/v1/orders/user/{userId})
	@PostMapping("/user/{userId}")
	public ResponseEntity<OrderResponseDto> placeOrder(@PathVariable Long userId) {
		OrderResponseDto orderResponse = orderService.placeOrder(userId);
		return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
	}

	// 2. Get Orders By User ID API (GET: /api/v1/orders/user/{userId})
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(@PathVariable Long userId) {
		List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
		return new ResponseEntity<>(orders, HttpStatus.OK);
	}
}