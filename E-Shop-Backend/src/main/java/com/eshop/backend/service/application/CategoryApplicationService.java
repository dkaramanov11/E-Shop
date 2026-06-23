package com.eshop.backend.service.application;

import com.eshop.backend.model.dto.CreateCategoryDto;
import com.eshop.backend.model.dto.DisplayCategoryDto;

import java.util.List;

public interface CategoryApplicationService {

    List<DisplayCategoryDto> findAll();

    DisplayCategoryDto findById(Long id);

    DisplayCategoryDto save(CreateCategoryDto category);

    DisplayCategoryDto update(Long id, CreateCategoryDto category);

    void deleteById(Long id);
}