package com.eshop.backend.web;

import com.eshop.backend.model.dto.CreateManufacturerDto;
import com.eshop.backend.model.dto.DisplayManufacturerDto;
import com.eshop.backend.service.application.ManufacturerApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manufacturers")
public class ManufacturerController {

    private final ManufacturerApplicationService manufacturerApplicationService;

    public ManufacturerController(ManufacturerApplicationService manufacturerApplicationService) {
        this.manufacturerApplicationService = manufacturerApplicationService;
    }

    @GetMapping
    public List<DisplayManufacturerDto> findAll() {
        return manufacturerApplicationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayManufacturerDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(manufacturerApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayManufacturerDto> save(@RequestBody CreateManufacturerDto manufacturer) {
        return ResponseEntity.ok(manufacturerApplicationService.save(manufacturer));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayManufacturerDto> update(@PathVariable Long id,
                                                         @RequestBody CreateManufacturerDto manufacturer) {
        return ResponseEntity.ok(manufacturerApplicationService.update(id, manufacturer));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        manufacturerApplicationService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}