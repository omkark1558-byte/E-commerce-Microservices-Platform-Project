package com.ecommerce.ecommerce_order_service.controller;

import com.ecommerce.ecommerce_order_service.dto.OrderRequest;
import com.ecommerce.ecommerce_order_service.entity.Order;
import com.ecommerce.ecommerce_order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping
	public ResponseEntity<Order> placeOrder(@Valid @RequestBody OrderRequest orderRequest) {
		Order order = orderService.placeOrder(orderRequest.getProductId(), orderRequest.getQuantity());
		return new ResponseEntity<>(order, HttpStatus.CREATED);
	}
}