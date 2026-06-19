package com.eshop.backend.service.domain.impl;

import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.model.exceptions.ManufacturerNotFoundException;
import com.eshop.backend.repository.ManufacturerRepository;
import com.eshop.backend.service.domain.ManufacturerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManufacturerServiceImpl implements ManufacturerService {

    private final ManufacturerRepository manufacturerRepository;

    public ManufacturerServiceImpl(ManufacturerRepository manufacturerRepository) {
        this.manufacturerRepository = manufacturerRepository;
    }

    @Override
    public List<Manufacturer> findAll() {
        return manufacturerRepository.findAll();
    }

    @Override
    public Manufacturer findById(Long id) {
        return manufacturerRepository.findById(id)
                .orElseThrow(() -> new ManufacturerNotFoundException(id));
    }

    @Override
    public Manufacturer save(Manufacturer manufacturer) {
        return manufacturerRepository.save(manufacturer);
    }

    @Override
    public Manufacturer update(Long id, Manufacturer manufacturer) {
        return manufacturerRepository.findById(id).map(existingManufacturer -> {
            existingManufacturer.setName(manufacturer.getName());
            existingManufacturer.setAddress(manufacturer.getAddress());
            return manufacturerRepository.save(existingManufacturer);
        }).orElseThrow(() -> new ManufacturerNotFoundException(id));
    }

    @Override
    public void deleteById(Long id) {
        if (!manufacturerRepository.existsById(id)) {
            throw new ManufacturerNotFoundException(id);
        }

        manufacturerRepository.deleteById(id);
    }
}