package com.eshop.backend.web;

import com.eshop.backend.model.dto.CreateCategoryDto;
import com.eshop.backend.model.dto.DisplayCategoryDto;
import com.eshop.backend.service.application.CategoryApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryApplicationService categoryApplicationService;

    public CategoryController(CategoryApplicationService categoryApplicationService) {
        this.categoryApplicationService = categoryApplicationService;
    }

    @GetMapping
    public List<DisplayCategoryDto> findAll() {
        return categoryApplicationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayCategoryDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(categoryApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayCategoryDto> save(@RequestBody CreateCategoryDto category) {
        return ResponseEntity.ok(categoryApplicationService.save(category));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayCategoryDto> update(@PathVariable Long id,
                                                     @RequestBody CreateCategoryDto category) {
        return ResponseEntity.ok(categoryApplicationService.update(id, category));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryApplicationService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}