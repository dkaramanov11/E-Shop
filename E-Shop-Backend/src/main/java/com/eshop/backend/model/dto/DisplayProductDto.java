package com.eshop.backend.model.dto;

import com.eshop.backend.model.domain.Product;

import java.util.List;
import java.util.stream.Collectors;

public record DisplayProductDto(
        Long id,
        String name,
        Double price,
        Integer quantity,
        String category,
        String manufacturer
) {
    public static DisplayProductDto from(Product product) {
        return new DisplayProductDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory().getName(),
                product.getManufacturer().getName()
        );
    }

    public static List<DisplayProductDto> from(List<Product> products) {
        return products.stream().map(DisplayProductDto::from).collect(Collectors.toList());
    }
}
