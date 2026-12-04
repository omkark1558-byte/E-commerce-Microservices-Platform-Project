package com.ecommerce.ecommerce_app.service;

import com.ecommerce.ecommerce_app.dto.CategoryRequestDto;
import com.ecommerce.ecommerce_app.dto.CategoryResponseDto;
import com.ecommerce.ecommerce_app.entity.Category;
import com.ecommerce.ecommerce_app.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce_app.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryService {

	private final CategoryRepository categoryRepository;

	// Constructor Injection (Industry Standard)
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	// 1. Create Category Method
	public CategoryResponseDto createCategory(CategoryRequestDto requestDto) {
		Category category = new Category();
		category.setName(requestDto.getName());
		category.setDescription(requestDto.getDescription());
		category.setSlug(requestDto.getSlug());

		Category savedCategory = categoryRepository.save(category);
		return CategoryResponseDto.fromEntity(savedCategory);
	}

	// 2. Get All Categories Method (Read-Only optimization)
	@Transactional(readOnly = true)
	public List<CategoryResponseDto> getAllCategories() {
		return categoryRepository.findAll().stream().map(CategoryResponseDto::fromEntity).collect(Collectors.toList());
	}

	// 3. Get Category By ID Method (Throws custom exception if not found)
	@Transactional(readOnly = true)
	public CategoryResponseDto getCategoryById(Long id) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
		return CategoryResponseDto.fromEntity(category);
	}
}