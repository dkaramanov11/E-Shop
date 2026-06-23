package com.eshop.backend.service.application;

import com.eshop.backend.model.dto.ShoppingCartDto;

import java.util.List;

public interface ShoppingCartApplicationService {

    List<ShoppingCartDto> findAll();

    ShoppingCartDto findById(Long id);

    ShoppingCartDto getActiveShoppingCart(String username);

    ShoppingCartDto addProductToShoppingCart(String username, Long productId);
}