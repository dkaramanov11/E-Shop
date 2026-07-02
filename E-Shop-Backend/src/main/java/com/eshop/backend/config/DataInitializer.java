package com.eshop.backend.config;

import com.eshop.backend.model.domain.Category;
import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.Role;
import com.eshop.backend.repository.CategoryRepository;
import com.eshop.backend.repository.ManufacturerRepository;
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

    public DataInitializer(CategoryRepository categoryRepository, ManufacturerRepository manufacturerRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.manufacturerRepository = manufacturerRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        categoryRepository.save(new Category("Sports", "Sports category"));
        categoryRepository.save(new Category("Food", "Food category"));
        categoryRepository.save(new Category("Music", "Music category"));

        manufacturerRepository.save(new Manufacturer("Nike", "USA"));
        manufacturerRepository.save(new Manufacturer("KFC", "USA"));
        manufacturerRepository.save(new Manufacturer("A Records", "UK"));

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
