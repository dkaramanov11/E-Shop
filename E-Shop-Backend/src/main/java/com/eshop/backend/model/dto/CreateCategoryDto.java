package com.eshop.backend.model.dto;

import com.eshop.backend.model.domain.Category;

import java.util.List;

public record CreateCategoryDto(String name, String description) {

    public static CreateCategoryDto from(Category category) {
        return new CreateCategoryDto(category.getName(), category.getDescription());
    }

    public Category toCategory() {
        return new Category(name, description);
    }

    public static List<CreateCategoryDto> from(List<Category> categories) {
        return categories.stream().map(CreateCategoryDto::from).toList();
    }

}
