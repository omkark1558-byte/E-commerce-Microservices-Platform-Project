package com.ecommerce.ecommerce_app.controller;

import com.ecommerce.ecommerce_app.dto.CategoryRequestDto;
import com.ecommerce.ecommerce_app.dto.CategoryResponseDto;
import com.ecommerce.ecommerce_app.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

	private final CategoryService categoryService;

	// Constructor Injection (Industry Standard)
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	// 1. Create Category API (POST: /api/v1/categories)
	@PostMapping
	public ResponseEntity<CategoryResponseDto> createCategory(@Valid @RequestBody CategoryRequestDto requestDto) {
		CategoryResponseDto createdCategory = categoryService.createCategory(requestDto);
		return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
	}

	// 2. Get All Categories API (GET: /api/v1/categories)
	@GetMapping
	public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
		List<CategoryResponseDto> categories = categoryService.getAllCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
	}

	// 3. Get Category By ID API (GET: /api/v1/categories/{id})
	@GetMapping("/{id}")
	public ResponseEntity<CategoryResponseDto> getCategoryById(@PathVariable Long id) {
		CategoryResponseDto category = categoryService.getCategoryById(id);
		return new ResponseEntity<>(category, HttpStatus.OK);
	}
}