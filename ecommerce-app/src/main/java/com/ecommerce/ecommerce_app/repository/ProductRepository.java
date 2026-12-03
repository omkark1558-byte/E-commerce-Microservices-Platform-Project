package com.ecommerce.ecommerce_app.repository;

import com.ecommerce.ecommerce_app.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	// Pagination aur Sorting support ke sath category wise products fetch karne ke
	Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
}