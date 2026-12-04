package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.PaymentRequestDto;
import com.ecommerce.ecommerce_app.dto.PaymentResponseDto;
import com.ecommerce.ecommerce_app.entity.Order;
import com.ecommerce.ecommerce_app.entity.Payment;
import com.ecommerce.ecommerce_app.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce_app.repository.OrderRepository;
import com.ecommerce.ecommerce_app.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class PaymentService {

	private final PaymentRepository paymentRepository;
	private final OrderRepository orderRepository;

	public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
		this.paymentRepository = paymentRepository;
		this.orderRepository = orderRepository;
	}

	public PaymentResponseDto processPayment(PaymentRequestDto requestDto) {
		Order order = orderRepository.findById(requestDto.getOrderId()).orElseThrow(
				() -> new ResourceNotFoundException("Order not found with id: " + requestDto.getOrderId()));

		// Create Mock Payment Record
		Payment payment = new Payment();
		payment.setOrder(order);
		payment.setAmount(requestDto.getAmount());
		payment.setPaymentMethod(requestDto.getPaymentMethod());
		payment.setStatus("SUCCESS"); // Mock success status
		payment.setPaymentDate(LocalDateTime.now());

		Payment savedPayment = paymentRepository.save(payment);

		// Update Order Status to PAID or COMPLETED
		order.setStatus("PAID");
		orderRepository.save(order);

		return PaymentResponseDto.fromEntity(savedPayment);
	}
}