package com.ecommerce.ecommerce_app.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class PaymentRequestDto {

	@NotNull(message = "Order ID is required")
	private Long orderId;

	@NotNull(message = "Amount is required")
	@DecimalMin(value = "0.01", message = "Amount must be greater than zero")
	private BigDecimal amount;

	@NotBlank(message = "Payment method is required")
	private String paymentMethod; // e.g., CREDIT_CARD, UPI,NET_BANKING

	// Constructors
	public PaymentRequestDto() {
	}

	public PaymentRequestDto(Long orderId, BigDecimal amount, String paymentMethod) {
		this.orderId = orderId;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
	}

	// Getters and Setters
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

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
}