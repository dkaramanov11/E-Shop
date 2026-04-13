package com.eshop.backend.service;

import com.eshop.backend.model.Product;
import com.eshop.backend.model.dto.ProductDto;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Optional<Product> save(ProductDto product);

    Optional<Product> update(Long id, ProductDto product);

    void deleteById(Long id);
}
