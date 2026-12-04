package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.ProductResponseDto;
import com.ecommerce.ecommerce_app.entity.Product;
import com.ecommerce.ecommerce_app.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce_app.repository.CategoryRepository;
import com.ecommerce.ecommerce_app.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductService {

	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	// Constructor Injection (Industry Standard)
	public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	// 1. Get All Products with Pagination (Read-Only optimization)
	@Transactional(readOnly = true)
	public Page<ProductResponseDto> getAllProducts(Pageable pageable) {
		Page<Product> productPage = productRepository.findAll(pageable);
		return productPage.map(ProductResponseDto::fromEntity);
	}

	// 2. Get Product By ID
	@Transactional(readOnly = true)
	public ProductResponseDto getProductById(Long id) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
		return ProductResponseDto.fromEntity(product);
	}

	// 3. Get Products By Category ID with Pagination
	@Transactional(readOnly = true)
	public Page<ProductResponseDto> getProductsByCategory(Long categoryId, Pageable pageable) {
		// Optional: Check if category exists first
		if (!categoryRepository.existsById(categoryId)) {
			throw new ResourceNotFoundException("Category not found with id: " + categoryId);
		}

		Page<Product> productPage = productRepository.findByCategoryId(categoryId, pageable);
		return productPage.map(ProductResponseDto::fromEntity);
	}
}