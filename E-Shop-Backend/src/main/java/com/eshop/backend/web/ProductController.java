package com.eshop.backend.web;

import com.eshop.backend.model.dto.CreateProductDto;
import com.eshop.backend.model.dto.DisplayProductDto;
import com.eshop.backend.service.application.ProductApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductApplicationService productApplicationService;

    public ProductController(ProductApplicationService productApplicationService) {
        this.productApplicationService = productApplicationService;
    }

    @GetMapping
    public List<DisplayProductDto> findAll() {
        return productApplicationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayProductDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(productApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayProductDto> save(@RequestBody CreateProductDto product) {
        return ResponseEntity.ok(productApplicationService.save(product));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayProductDto> update(@PathVariable Long id,
                                                    @RequestBody CreateProductDto product) {
        return ResponseEntity.ok(productApplicationService.update(id, product));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productApplicationService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}