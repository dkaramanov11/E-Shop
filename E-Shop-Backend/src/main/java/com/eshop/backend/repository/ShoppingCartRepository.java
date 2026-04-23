package com.eshop.backend.repository;

import com.eshop.backend.model.domain.ShoppingCart;
import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.ShoppingCartStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
    Optional<ShoppingCart> findByUserAndStatus(User user, ShoppingCartStatus status);
}