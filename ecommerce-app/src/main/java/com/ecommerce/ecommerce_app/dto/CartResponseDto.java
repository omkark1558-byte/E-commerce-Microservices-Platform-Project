package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.Cart;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class CartResponseDto {

	private Long id;
	private Long userId;
	private List<CartItemResponseDto> items;
	private BigDecimal totalPrice;

	// Constructors
	public CartResponseDto() {
	}

	public CartResponseDto(Long id, Long userId, List<CartItemResponseDto> items, BigDecimal totalPrice) {
		this.id = id;
		this.userId = userId;
		this.items = items;
		this.totalPrice = totalPrice;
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

	public List<CartItemResponseDto> getItems() {
		return items;
	}

	public void setItems(List<CartItemResponseDto> items) {
		this.items = items;
	}

	public BigDecimal getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}

	// Mapper from Entity
	public static CartResponseDto fromEntity(Cart cart) {
		if (cart == null)
			return null;

		CartResponseDto dto = new CartResponseDto();
		dto.setId(cart.getId());
		if (cart.getUser() != null) {
			dto.setUserId(cart.getUser().getId());
		}

		List<CartItemResponseDto> itemDtos = null;
		if (cart.getItems() != null) {
			itemDtos = cart.getItems().stream().map(CartItemResponseDto::fromEntity).collect(Collectors.toList());
		}
		dto.setItems(itemDtos);

		// Calculate total price of the cart
		BigDecimal total = BigDecimal.ZERO;
		if (cart.getItems() != null) {
			for (var item : cart.getItems()) {
				if (item.getProduct() != null && item.getProduct().getPrice() != null) {
					BigDecimal itemTotal = item.getProduct().getPrice()
							.multiply(BigDecimal.valueOf(item.getQuantity()));
					total = total.add(itemTotal);
				}
			}
		}
		dto.setTotalPrice(total);

		return dto;
	}
}