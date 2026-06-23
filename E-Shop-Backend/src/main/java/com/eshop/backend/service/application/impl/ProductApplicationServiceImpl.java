package com.eshop.backend.service.application.impl;

import com.eshop.backend.model.domain.Category;
import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.model.domain.Product;
import com.eshop.backend.model.dto.CreateProductDto;
import com.eshop.backend.model.dto.DisplayProductDto;
import com.eshop.backend.service.application.ProductApplicationService;
import com.eshop.backend.service.domain.CategoryService;
import com.eshop.backend.service.domain.ManufacturerService;
import com.eshop.backend.service.domain.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductApplicationServiceImpl implements ProductApplicationService {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ManufacturerService manufacturerService;

    public ProductApplicationServiceImpl(ProductService productService,
                                         CategoryService categoryService,
                                         ManufacturerService manufacturerService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.manufacturerService = manufacturerService;
    }

    @Override
    public List<DisplayProductDto> findAll() {
        return DisplayProductDto.from(productService.findAll());
    }

    @Override
    public DisplayProductDto findById(Long id) {
        return DisplayProductDto.from(productService.findById(id));
    }

    @Override
    public DisplayProductDto save(CreateProductDto product) {
        Category category = categoryService.findById(product.category());
        Manufacturer manufacturer = manufacturerService.findById(product.manufacturer());

        Product savedProduct = productService.save(product.toProduct(category, manufacturer));

        return DisplayProductDto.from(savedProduct);
    }

    @Override
    public DisplayProductDto update(Long id, CreateProductDto product) {
        Category category = categoryService.findById(product.category());
        Manufacturer manufacturer = manufacturerService.findById(product.manufacturer());

        Product updatedProduct = productService.update(id, product.toProduct(category, manufacturer));

        return DisplayProductDto.from(updatedProduct);
    }

    @Override
    public void deleteById(Long id) {
        productService.deleteById(id);
    }
}