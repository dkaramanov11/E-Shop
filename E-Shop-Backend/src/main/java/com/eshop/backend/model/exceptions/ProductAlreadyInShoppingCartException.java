package com.eshop.backend.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ProductAlreadyInShoppingCartException extends RuntimeException {

    public ProductAlreadyInShoppingCartException(Long productId, String username) {
        super("Product with id " + productId +
                " is already in shopping cart for user " + username + ".");
    }
}