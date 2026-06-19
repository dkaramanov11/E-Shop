package com.eshop.backend.service.domain;

import com.eshop.backend.model.domain.ShoppingCart;
import com.eshop.backend.model.domain.User;

import java.util.List;

public interface ShoppingCartService {

    List<ShoppingCart> findAll();

    ShoppingCart findById(Long id);

    ShoppingCart getActiveShoppingCart(User user);

    ShoppingCart addProductToShoppingCart(String username, Long productId);
}