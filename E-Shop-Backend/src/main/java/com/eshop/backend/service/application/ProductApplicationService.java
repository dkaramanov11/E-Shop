package com.eshop.backend.service.application;

import com.eshop.backend.model.dto.CreateProductDto;
import com.eshop.backend.model.dto.DisplayProductDto;

import java.util.List;

public interface ProductApplicationService {

    List<DisplayProductDto> findAll();

    DisplayProductDto findById(Long id);

    DisplayProductDto save(CreateProductDto product);

    DisplayProductDto update(Long id, CreateProductDto product);

    void deleteById(Long id);
}