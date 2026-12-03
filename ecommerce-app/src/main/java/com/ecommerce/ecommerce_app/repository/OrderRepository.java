package com.ecommerce.ecommerce_app.repository;

import com.ecommerce.ecommerce_app.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	// User ID ke through saare orders fetch karne ke liye method
	List<Order> findByUserId(Long userId);
}