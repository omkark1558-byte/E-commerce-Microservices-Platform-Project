package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.OrderItem;
import java.math.BigDecimal;

public class OrderItemResponseDto {

	private Long id;
	private Long productId;
	private String productName;
	private BigDecimal price;
	private Integer quantity;
	private BigDecimal subtotal;

	// Constructors
	public OrderItemResponseDto() {
	}

	public OrderItemResponseDto(Long id, Long productId, String productName, BigDecimal price, Integer quantity,
			BigDecimal subtotal) {
		this.id = id;
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.subtotal = subtotal;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	// Mapper from Entity
	public static OrderItemResponseDto fromEntity(OrderItem orderItem) {
		if (orderItem == null)
			return null;

		OrderItemResponseDto dto = new OrderItemResponseDto();
		dto.setId(orderItem.getId());
		dto.setQuantity(orderItem.getQuantity());

		if (orderItem.getProduct() != null) {
			dto.setProductId(orderItem.getProduct().getId());
			dto.setProductName(orderItem.getProduct().getName());
			dto.setPrice(orderItem.getPrice());

			if (orderItem.getPrice() != null && orderItem.getQuantity() != null) {
				BigDecimal sub = orderItem.getPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity()));
				dto.setSubtotal(sub);
			}
		}

		return dto;
	}
}