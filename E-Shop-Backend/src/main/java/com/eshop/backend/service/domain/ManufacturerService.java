package com.eshop.backend.service.domain;

import com.eshop.backend.model.domain.Manufacturer;

import java.util.List;

public interface ManufacturerService {

    List<Manufacturer> findAll();

    Manufacturer findById(Long id);

    Manufacturer save(Manufacturer manufacturer);

    Manufacturer update(Long id, Manufacturer manufacturer);

    void deleteById(Long id);
}