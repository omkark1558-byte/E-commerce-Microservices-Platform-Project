package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.PaymentRequestDto;
import com.ecommerce.ecommerce_app.dto.PaymentResponseDto;
import com.ecommerce.ecommerce_app.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

	private final PaymentService paymentService;

	// Constructor Injection (Industry Standard)
	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	// Process Payment API (POST: /api/v1/payments/process)
	@PostMapping("/process")
	public ResponseEntity<PaymentResponseDto> processPayment(@Valid @RequestBody PaymentRequestDto requestDto) {
		PaymentResponseDto paymentResponse = paymentService.processPayment(requestDto);
		return new ResponseEntity<>(paymentResponse, HttpStatus.OK);
	}
}