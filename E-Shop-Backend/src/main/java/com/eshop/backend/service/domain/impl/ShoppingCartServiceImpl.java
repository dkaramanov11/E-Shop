package com.eshop.backend.service.domain.impl;

import com.eshop.backend.model.domain.Product;
import com.eshop.backend.model.domain.ShoppingCart;
import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.ShoppingCartStatus;
import com.eshop.backend.model.exceptions.ProductAlreadyInShoppingCartException;
import com.eshop.backend.model.exceptions.ProductNotFoundException;
import com.eshop.backend.model.exceptions.ShoppingCartNotFoundException;
import com.eshop.backend.repository.ProductRepository;
import com.eshop.backend.repository.ShoppingCartRepository;
import com.eshop.backend.service.domain.ShoppingCartService;
import com.eshop.backend.service.domain.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductRepository productRepository;
    private final UserService userService;

    public ShoppingCartServiceImpl(ShoppingCartRepository shoppingCartRepository,
                                   ProductRepository productRepository,
                                   UserService userService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productRepository = productRepository;
        this.userService = userService;
    }

    @Override
    public List<ShoppingCart> findAll() {
        return shoppingCartRepository.findAll();
    }

    @Override
    public ShoppingCart findById(Long id) {
        return shoppingCartRepository.findById(id)
                .orElseThrow(() -> new ShoppingCartNotFoundException(id));
    }

    @Override
    public ShoppingCart getActiveShoppingCart(User user) {
        return shoppingCartRepository
                .findByUserAndStatus(user, ShoppingCartStatus.CREATED)
                .orElseGet(() -> shoppingCartRepository.save(new ShoppingCart(user)));
    }

    @Override
    public ShoppingCart addProductToShoppingCart(String username, Long productId) {
        User user = (User) userService.loadUserByUsername(username);

        ShoppingCart shoppingCart = getActiveShoppingCart(user);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        if (shoppingCart.getProducts().contains(product)) {
            throw new ProductAlreadyInShoppingCartException(productId, username);
        }

        shoppingCart.getProducts().add(product);

        return shoppingCartRepository.save(shoppingCart);
    }
}