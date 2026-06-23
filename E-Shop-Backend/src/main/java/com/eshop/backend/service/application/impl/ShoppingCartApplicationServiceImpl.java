package com.eshop.backend.service.application.impl;

import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.dto.ShoppingCartDto;
import com.eshop.backend.service.application.ShoppingCartApplicationService;
import com.eshop.backend.service.domain.ShoppingCartService;
import com.eshop.backend.service.domain.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingCartApplicationServiceImpl implements ShoppingCartApplicationService {

    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartApplicationServiceImpl(ShoppingCartService shoppingCartService,
                                              UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @Override
    public List<ShoppingCartDto> findAll() {
        return ShoppingCartDto.from(shoppingCartService.findAll());
    }

    @Override
    public ShoppingCartDto findById(Long id) {
        return ShoppingCartDto.from(shoppingCartService.findById(id));
    }

    @Override
    public ShoppingCartDto getActiveShoppingCart(String username) {
        User user = (User) userService.loadUserByUsername(username);
        return ShoppingCartDto.from(shoppingCartService.getActiveShoppingCart(user));
    }

    @Override
    public ShoppingCartDto addProductToShoppingCart(String username, Long productId) {
        return ShoppingCartDto.from(
                shoppingCartService.addProductToShoppingCart(username, productId)
        );
    }
}