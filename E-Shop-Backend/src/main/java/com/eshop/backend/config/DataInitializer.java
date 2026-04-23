package com.eshop.backend.config;

import com.eshop.backend.model.domain.Category;
import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.repository.CategoryRepository;
import com.eshop.backend.repository.ManufacturerRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final CategoryRepository categoryRepository;
    private final ManufacturerRepository manufacturerRepository;

    public DataInitializer(CategoryRepository categoryRepository, ManufacturerRepository manufacturerRepository) {
        this.categoryRepository = categoryRepository;
        this.manufacturerRepository = manufacturerRepository;
    }

    @PostConstruct
    public void init() {
        categoryRepository.save(new Category("Sports", "Sports category"));
        categoryRepository.save(new Category("Food", "Food category"));
        categoryRepository.save(new Category("Music", "Music category"));

        manufacturerRepository.save(new Manufacturer("Nike", "USA"));
        manufacturerRepository.save(new Manufacturer("KFC", "USA"));
        manufacturerRepository.save(new Manufacturer("A Records", "UK"));
    }

}
