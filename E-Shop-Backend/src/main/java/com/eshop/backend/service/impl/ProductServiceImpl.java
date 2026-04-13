package com.eshop.backend.service.impl;

import com.eshop.backend.model.Product;
import com.eshop.backend.model.dto.ProductDto;
import com.eshop.backend.repository.CategoryRepository;
import com.eshop.backend.repository.ManufacturerRepository;
import com.eshop.backend.repository.ProductRepository;
import com.eshop.backend.service.CategoryService;
import com.eshop.backend.service.ManufacturerService;
import com.eshop.backend.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ManufacturerService manufacturerService;
    private final CategoryService categoryService;

    public ProductServiceImpl(ProductRepository productRepository, ManufacturerService manufacturerService, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.manufacturerService = manufacturerService;
        this.categoryService = categoryService;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Optional<Product> save(ProductDto product) {
        if (product.getCategory() != null &&
                categoryService.findById(product.getCategory()).isPresent() &&
                product.getManufacturer() != null &&
                manufacturerService.findById(product.getManufacturer()).isPresent()) {
            return Optional.of(
                    productRepository.save(new Product(product.getName(), product.getPrice(), product.getQuantity(),
                            categoryService.findById(product.getCategory()).get(),
                            manufacturerService.findById(product.getManufacturer()).get())));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Product> update(Long id, ProductDto product) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    if (product.getName() != null) {
                        existingProduct.setName(product.getName());
                    }
                    if (product.getPrice() != null) {
                        existingProduct.setPrice(product.getPrice());
                    }
                    if (product.getQuantity() != null) {
                        existingProduct.setQuantity(product.getQuantity());
                    }
                    if (product.getCategory() != null && categoryService.findById(product.getCategory()).isPresent()) {
                        existingProduct.setCategory(categoryService.findById(product.getCategory()).get());
                    }
                    if (product.getManufacturer() != null && manufacturerService.findById(product.getManufacturer()).isPresent()) {
                        existingProduct.setManufacturer(manufacturerService.findById(product.getManufacturer()).get());
                    }
                    return productRepository.save(existingProduct);
                });

    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
