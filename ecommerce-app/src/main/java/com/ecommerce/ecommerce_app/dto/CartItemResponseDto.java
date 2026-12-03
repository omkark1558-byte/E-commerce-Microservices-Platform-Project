package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.CartItem;
import java.math.BigDecimal;

public class CartItemResponseDto {

	private Long id;
	private Long productId;
	private String productName;
	private BigDecimal price;
	private Integer quantity;
	private BigDecimal subtotal;

	// Constructors
	public CartItemResponseDto() {
	}

	public CartItemResponseDto(Long id, Long productId, String productName, BigDecimal price, Integer quantity,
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
	public static CartItemResponseDto fromEntity(CartItem cartItem) {
		if (cartItem == null)
			return null;

		CartItemResponseDto dto = new CartItemResponseDto();
		dto.setId(cartItem.getId());
		dto.setQuantity(cartItem.getQuantity());

		if (cartItem.getProduct() != null) {
			dto.setProductId(cartItem.getProduct().getId());
			dto.setProductName(cartItem.getProduct().getName());
			dto.setPrice(cartItem.getProduct().getPrice());

			if (cartItem.getProduct().getPrice() != null && cartItem.getQuantity() != null) {
				BigDecimal sub = cartItem.getProduct().getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()));
				dto.setSubtotal(sub);
			}
		}

		return dto;
	}
}