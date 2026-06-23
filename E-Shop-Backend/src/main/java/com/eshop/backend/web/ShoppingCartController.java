package com.eshop.backend.web;

import com.eshop.backend.model.dto.ShoppingCartDto;
import com.eshop.backend.service.application.ShoppingCartApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-cart")
public class ShoppingCartController {

    private final ShoppingCartApplicationService shoppingCartApplicationService;

    public ShoppingCartController(ShoppingCartApplicationService shoppingCartApplicationService) {
        this.shoppingCartApplicationService = shoppingCartApplicationService;
    }

    @GetMapping
    public List<ShoppingCartDto> findAll() {
        return shoppingCartApplicationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShoppingCartDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(
                shoppingCartApplicationService.findById(id)
        );
    }

    @GetMapping("/active/{username}")
    public ResponseEntity<ShoppingCartDto> getActiveShoppingCart(
            @PathVariable String username) {

        return ResponseEntity.ok(
                shoppingCartApplicationService.getActiveShoppingCart(username)
        );
    }

    @PostMapping("/add-product/{username}/{productId}")
    public ResponseEntity<ShoppingCartDto> addProductToShoppingCart(
            @PathVariable String username,
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                shoppingCartApplicationService
                        .addProductToShoppingCart(username, productId)
        );
    }
}