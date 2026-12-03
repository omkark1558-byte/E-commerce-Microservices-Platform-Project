package com.ecommerce.ecommerce_app.dto;

import com.ecommerce.ecommerce_app.entity.Category;
import java.time.LocalDateTime;

public class CategoryResponseDto {

	private Long id;
	private String name;
	private String description;
	private String slug;
	private LocalDateTime createdAt;

	// Default Constructor
	public CategoryResponseDto() {
	}

	// All-Args Constructor
	public CategoryResponseDto(Long id, String name, String description, String slug, LocalDateTime createdAt) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.slug = slug;
		this.createdAt = createdAt;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	// Manual Mapper Helper Method
	public static CategoryResponseDto fromEntity(Category category) {
		if (category == null) {
			return null;
		}

		CategoryResponseDto dto = new CategoryResponseDto();
		dto.setId(category.getId());
		dto.setName(category.getName());
		dto.setDescription(category.getDescription());
		dto.setSlug(category.getSlug());
		dto.setCreatedAt(category.getCreatedAt());

		return dto;
	}
}