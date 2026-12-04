package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.OrderResponseDto;
import com.ecommerce.ecommerce_app.entity.Cart;
import com.ecommerce.ecommerce_app.entity.CartItem;
import com.ecommerce.ecommerce_app.entity.Order;
import com.ecommerce.ecommerce_app.entity.OrderItem;
import com.ecommerce.ecommerce_app.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce_app.repository.CartRepository;
import com.ecommerce.ecommerce_app.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

	private final OrderRepository orderRepository;
	private final CartRepository cartRepository;

	public OrderService(OrderRepository orderRepository, CartRepository cartRepository) {
		this.orderRepository = orderRepository;
		this.cartRepository = cartRepository;
	}

	// Place Order from User Cart
	public OrderResponseDto placeOrder(Long userId) {
		Cart cart = cartRepository.findByUserId(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));

		if (cart.getItems() == null || cart.getItems().isEmpty()) {
			throw new RuntimeException("Cart is empty, cannot place order!");
		}

		Order order = new Order();
		order.setUser(cart.getUser());
		order.setStatus("PENDING");
		order.setCreatedAt(java.time.LocalDateTime.now());

		List<OrderItem> orderItems = new ArrayList<>();
		BigDecimal totalAmount = BigDecimal.ZERO;

		for (CartItem cartItem : cart.getItems()) {
			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(order);
			orderItem.setProduct(cartItem.getProduct());
			orderItem.setQuantity(cartItem.getQuantity());
			orderItem.setPrice(cartItem.getProduct().getPrice());

			BigDecimal itemTotal = cartItem.getProduct().getPrice()
					.multiply(BigDecimal.valueOf(cartItem.getQuantity()));
			totalAmount = totalAmount.add(itemTotal);

			orderItems.add(orderItem);
		}

		order.setItems(orderItems);
		order.setTotalPrice(totalAmount);

		// Save order and clear cart
		Order savedOrder = orderRepository.save(order);
		cart.getItems().clear();
		cartRepository.save(cart);

		return OrderResponseDto.fromEntity(savedOrder);
	}

	// Get Orders by User ID
	@Transactional(readOnly = true)
	public List<OrderResponseDto> getOrdersByUserId(Long userId) {
		List<Order> orders = orderRepository.findByUserId(userId);
		return orders.stream().map(OrderResponseDto::fromEntity).collect(Collectors.toList());
	}
}