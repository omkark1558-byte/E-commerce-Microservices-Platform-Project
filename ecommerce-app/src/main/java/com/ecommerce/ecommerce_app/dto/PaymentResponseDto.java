package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.Payment;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponseDto {

	private Long id;
	private Long orderId;
	private BigDecimal amount;
	private String paymentStatus;
	private String paymentMethod;
	private LocalDateTime paymentDate;

	// Constructors
	public PaymentResponseDto() {
	}

	public PaymentResponseDto(Long id, Long orderId, BigDecimal amount, String paymentStatus, String paymentMethod,
			LocalDateTime paymentDate) {
		this.id = id;
		this.orderId = orderId;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
		this.paymentMethod = paymentMethod;
		this.paymentDate = paymentDate;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	// Mapper from Entity
	public static PaymentResponseDto fromEntity(Payment payment) {
		if (payment == null)
			return null;

		PaymentResponseDto dto = new PaymentResponseDto();
		dto.setId(payment.getId());
		if (payment.getOrder() != null) {
			dto.setOrderId(payment.getOrder().getId());
		}
		dto.setAmount(payment.getAmount());
		dto.setPaymentStatus(payment.getStatus());
		dto.setPaymentMethod(payment.getPaymentMethod());
		dto.setPaymentDate(payment.getPaymentDate());

		return dto;
	}
}