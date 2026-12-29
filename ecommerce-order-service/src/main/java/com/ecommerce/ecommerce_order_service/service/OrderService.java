package com.ecommerce.ecommerce_order_service.service;

import com.ecommerce.ecommerce_order_service.client.ProductClient;
import com.ecommerce.ecommerce_order_service.dto.ProductDto;
import com.ecommerce.ecommerce_order_service.entity.Order;
import com.ecommerce.ecommerce_order_service.entity.OrderItem;
import com.ecommerce.ecommerce_order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "placeOrderFallback")
    public Order placeOrder(Long productId, Integer quantity) {
        // 1. Feign client call to product-service to get product details
        ProductDto product = productClient.getProductById(productId);

        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock available!");
        }

        // 2. Reduce Stock in product-service via Feign client before placing order
        productClient.reduceStock(productId, quantity);

        // 3. Calculate Total Price
        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));

        // 4. Create Order Entity
        Order order = new Order();
        order.setOrderTrackingNumber(UUID.randomUUID().toString());
        order.setStatus("CREATED");
        order.setTotalPrice(totalPrice);

        OrderItem orderItem = new OrderItem();
        orderItem.setProductId(productId);
        orderItem.setQuantity(quantity);
        orderItem.setPrice(product.getPrice());
        orderItem.setOrder(order);

        order.setOrderItems(Collections.singletonList(orderItem));

        // 5. Save to Database
        return orderRepository.save(order);
    }

    // Fallback Method (Must match return type and have Exception parameter at the end)
    public Order placeOrderFallback(Long productId, Integer quantity, Exception e) {
        Order fallbackOrder = new Order();
        fallbackOrder.setOrderTrackingNumber("FALLBACK-TRACKING-NUMBER");
        fallbackOrder.setStatus("FAILED_SERVICE_DOWN");
        fallbackOrder.setTotalPrice(BigDecimal.ZERO);
        return fallbackOrder;
    }
}