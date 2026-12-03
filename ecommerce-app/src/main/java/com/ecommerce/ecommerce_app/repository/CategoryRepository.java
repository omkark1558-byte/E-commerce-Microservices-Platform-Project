package com.ecommerce.ecommerce_app.repository;

import com.ecommerce.ecommerce_app.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

	// Slug ke through category find karne ke liye optional method
	Optional<Category> findBySlug(String slug);
}