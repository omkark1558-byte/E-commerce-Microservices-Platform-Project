package com.ecommerce.ecommerce_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryRequestDto {

	@NotBlank(message = "Category name is required")
	@Size(max = 100, message = "Category name must not exceed 100 characters")
	private String name;

	private String description;

	@NotBlank(message = "Slug is required")
	@Size(max = 150, message = "Slug must not exceed 150 characters")
	private String slug;

	// Default Constructor
	public CategoryRequestDto() {
	}

	// All-Args Constructor
	public CategoryRequestDto(String name, String description, String slug) {
		this.name = name;
		this.description = description;
		this.slug = slug;
	}

	// Getters and Setters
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
}