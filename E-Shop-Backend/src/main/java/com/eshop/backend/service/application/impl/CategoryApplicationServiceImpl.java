package com.eshop.backend.service.application.impl;

import com.eshop.backend.model.domain.Category;
import com.eshop.backend.model.dto.CreateCategoryDto;
import com.eshop.backend.model.dto.DisplayCategoryDto;
import com.eshop.backend.service.application.CategoryApplicationService;
import com.eshop.backend.service.domain.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryApplicationServiceImpl implements CategoryApplicationService {

    private final CategoryService categoryService;

    public CategoryApplicationServiceImpl(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public List<DisplayCategoryDto> findAll() {
        return DisplayCategoryDto.from(categoryService.findAll());
    }

    @Override
    public DisplayCategoryDto findById(Long id) {
        return DisplayCategoryDto.from(categoryService.findById(id));
    }

    @Override
    public DisplayCategoryDto save(CreateCategoryDto category) {
        Category savedCategory = categoryService.save(
                category.toCategory()
        );

        return DisplayCategoryDto.from(savedCategory);
    }

    @Override
    public DisplayCategoryDto update(Long id, CreateCategoryDto category) {
        Category updatedCategory = categoryService.update(
                id,
                category.toCategory()
        );

        return DisplayCategoryDto.from(updatedCategory);
    }

    @Override
    public void deleteById(Long id) {
        categoryService.deleteById(id);
    }
}