package com.eshop.backend.model.dto;

import com.eshop.backend.model.domain.ShoppingCart;
import com.eshop.backend.model.enumerations.ShoppingCartStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ShoppingCartDto(
        Long id,
        LocalDateTime dateCreated,
        DisplayUserDto user,
        List<DisplayProductDto> products,
        ShoppingCartStatus status

) {
    public static ShoppingCartDto from(ShoppingCart shoppingCart) {
        return new ShoppingCartDto(
                shoppingCart.getId(),
                shoppingCart.getDateCreated(),
                DisplayUserDto.from(shoppingCart.getUser()),
                DisplayProductDto.from(shoppingCart.getProducts()),
                shoppingCart.getStatus()
        );
    }
    public static List<ShoppingCartDto> from(List<ShoppingCart> shoppingCarts) {
        return shoppingCarts.stream()
                .map(ShoppingCartDto::from)
                .toList();
    }
}
