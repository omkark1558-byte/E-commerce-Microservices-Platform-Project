package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.AddToCartRequestDto;
import com.ecommerce.ecommerce_app.dto.CartResponseDto;
import com.ecommerce.ecommerce_app.entity.Cart;
import com.ecommerce.ecommerce_app.entity.CartItem;
import com.ecommerce.ecommerce_app.entity.Product;
import com.ecommerce.ecommerce_app.entity.User;
import com.ecommerce.ecommerce_app.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce_app.repository.CartRepository;
import com.ecommerce.ecommerce_app.repository.ProductRepository;
import com.ecommerce.ecommerce_app.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
@Transactional
public class CartService {

	private final CartRepository cartRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;

	// Constructor Injection (Industry Standard)
	public CartService(CartRepository cartRepository, ProductRepository productRepository,
			UserRepository userRepository) {
		this.cartRepository = cartRepository;
		this.productRepository = productRepository;
		this.userRepository = userRepository;
	}

	// Add item to user's cart
	public CartResponseDto addToCart(Long userId, AddToCartRequestDto request) {
		// 1. Fetch user or throw ResourceNotFoundException
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		// 2. Fetch product or throw ResourceNotFoundException
		Product product = productRepository.findById(request.getProductId()).orElseThrow(
				() -> new ResourceNotFoundException("Product not found with id: " + request.getProductId()));

		// Check stock availability
		if (product.getStockQuantity() < request.getQuantity()) {
			throw new RuntimeException("Insufficient stock available for product: " + product.getName());
		}

		// 3. Find active cart for the user or create a new one
		Cart cart = cartRepository.findByUserId(userId).orElseGet(() -> {
			Cart newCart = new Cart();
			newCart.setUser(user);
			newCart.setItems(new ArrayList<>());
			return cartRepository.save(newCart);
		});

		// 4. Check if product already exists in cart items
		boolean itemExists = false;
		if (cart.getItems() != null) {
			for (CartItem item : cart.getItems()) {
				if (item.getProduct().getId().equals(product.getId())) {
					// Update quantity
					item.setQuantity(item.getQuantity() + request.getQuantity());
					itemExists = true;
					break;
				}
			}
		}

		// If item does not exist in cart, create a new CartItem
		if (!itemExists) {
			CartItem newItem = new CartItem();
			newItem.setCart(cart);
			newItem.setProduct(product);
			newItem.setQuantity(request.getQuantity());
			cart.getItems().add(newItem);
		}

		// 5. Save and return CartResponseDto
		Cart savedCart = cartRepository.save(cart);
		return CartResponseDto.fromEntity(savedCart);
	}

	// Get Cart by User ID
	@Transactional(readOnly = true)
	public CartResponseDto getCartByUserId(Long userId) {
		Cart cart = cartRepository.findByUserId(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));
		return CartResponseDto.fromEntity(cart);
	}
}