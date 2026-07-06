package com.eshop.backend.config;

import com.eshop.backend.model.domain.Category;
import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.model.domain.Product;
import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.Role;
import com.eshop.backend.repository.CategoryRepository;
import com.eshop.backend.repository.ManufacturerRepository;
import com.eshop.backend.repository.ProductRepository;
import com.eshop.backend.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final CategoryRepository categoryRepository;
    private final ManufacturerRepository manufacturerRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ProductRepository productRepository;

    public DataInitializer(CategoryRepository categoryRepository, ManufacturerRepository manufacturerRepository, UserRepository userRepository, PasswordEncoder passwordEncoder, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.manufacturerRepository = manufacturerRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void init() {
        Category sports = categoryRepository.save(
                new Category("Sports", "Sports category"));

        Category food = categoryRepository.save(
                new Category("Food", "Food category"));

        Category music = categoryRepository.save(
                new Category("Music", "Music category"));

        Manufacturer nike = manufacturerRepository.save(
                new Manufacturer("Nike", "USA"));

        Manufacturer kfc = manufacturerRepository.save(
                new Manufacturer("KFC", "USA"));

        Manufacturer records = manufacturerRepository.save(
                new Manufacturer("A Records", "UK"));

        productRepository.save(
                new Product("Football", 20.0, 15, sports, nike));

        productRepository.save(
                new Product("Burger", 5.0, 50, food, kfc));

        productRepository.save(
                new Product("Vinyl Album", 30.0, 8, music, records));

        userRepository.save(
                new User(
                        "admin",
                        passwordEncoder.encode("admin"),
                        "Admin",
                        "Admin",
                        Role.ROLE_ADMIN
                ));
    }

}
