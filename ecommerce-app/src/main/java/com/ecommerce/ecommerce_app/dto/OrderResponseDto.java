package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.Order;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class OrderResponseDto {

	private Long id;
	private Long userId;
	private BigDecimal totalPrice;
	private String status;
	private List<OrderItemResponseDto> items;
	private LocalDateTime createdAt;

	// Constructors
	public OrderResponseDto() {
	}

	public OrderResponseDto(Long id, Long userId, BigDecimal totalPrice, String status,
			List<OrderItemResponseDto> items, LocalDateTime createdAt) {
		this.id = id;
		this.userId = userId;
		this.totalPrice = totalPrice;
		this.status = status;
		this.items = items;
		this.createdAt = createdAt;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public BigDecimal getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<OrderItemResponseDto> getItems() {
		return items;
	}

	public void setItems(List<OrderItemResponseDto> items) {
		this.items = items;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	// Mapper from Entity
	public static OrderResponseDto fromEntity(Order order) {
		if (order == null)
			return null;

		OrderResponseDto dto = new OrderResponseDto();
		dto.setId(order.getId());
		if (order.getUser() != null) {
			dto.setUserId(order.getUser().getId());
		}
		dto.setTotalPrice(order.getTotalPrice());
		dto.setStatus(order.getStatus());
		dto.setCreatedAt(order.getCreatedAt());

		if (order.getItems() != null) {
			List<OrderItemResponseDto> itemDtos = order.getItems().stream().map(OrderItemResponseDto::fromEntity)
					.collect(Collectors.toList());
			dto.setItems(itemDtos);
		}

		return dto;
	}
}