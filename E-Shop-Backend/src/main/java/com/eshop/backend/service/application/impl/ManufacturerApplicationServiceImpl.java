package com.eshop.backend.service.application.impl;

import com.eshop.backend.model.domain.Manufacturer;
import com.eshop.backend.model.dto.CreateManufacturerDto;
import com.eshop.backend.model.dto.DisplayManufacturerDto;
import com.eshop.backend.service.application.ManufacturerApplicationService;
import com.eshop.backend.service.domain.ManufacturerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManufacturerApplicationServiceImpl implements ManufacturerApplicationService {

    private final ManufacturerService manufacturerService;

    public ManufacturerApplicationServiceImpl(ManufacturerService manufacturerService) {
        this.manufacturerService = manufacturerService;
    }

    @Override
    public List<DisplayManufacturerDto> findAll() {
        return DisplayManufacturerDto.from(manufacturerService.findAll());
    }

    @Override
    public DisplayManufacturerDto findById(Long id) {
        return DisplayManufacturerDto.from(manufacturerService.findById(id));
    }

    @Override
    public DisplayManufacturerDto save(CreateManufacturerDto manufacturer) {
        Manufacturer savedManufacturer = manufacturerService.save(
                manufacturer.toManufacturer()
        );

        return DisplayManufacturerDto.from(savedManufacturer);
    }

    @Override
    public DisplayManufacturerDto update(Long id, CreateManufacturerDto manufacturer) {
        Manufacturer updatedManufacturer = manufacturerService.update(
                id,
                manufacturer.toManufacturer()
        );

        return DisplayManufacturerDto.from(updatedManufacturer);
    }

    @Override
    public void deleteById(Long id) {
        manufacturerService.deleteById(id);
    }
}