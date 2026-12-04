package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.ProductResponseDto;
import com.ecommerce.ecommerce_app.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	private final ProductService productService;

	// Constructor Injection (Industry Standard)
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// 1. Get All Products with Pagination and Sorting (GET: /api/v1/products)
	@GetMapping
	public ResponseEntity<Page<ProductResponseDto>> getAllProducts(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
		Page<ProductResponseDto> products = productService.getAllProducts(pageable);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}

	// 2. Get Product By ID API (GET: /api/v1/products/{id})
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
		ProductResponseDto product = productService.getProductById(id);
		return new ResponseEntity<>(product, HttpStatus.OK);
	}

	// 3. Get Products By Category ID with Pagination (GET:
	// /api/v1/products/category/{categoryId})
	@GetMapping("/category/{categoryId}")
	public ResponseEntity<Page<ProductResponseDto>> getProductsByCategory(@PathVariable Long categoryId,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
		Page<ProductResponseDto> products = productService.getProductsByCategory(categoryId, pageable);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
}