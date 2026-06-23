package com.eshop.backend.service.application;

import com.eshop.backend.model.dto.CreateManufacturerDto;
import com.eshop.backend.model.dto.DisplayManufacturerDto;

import java.util.List;

public interface ManufacturerApplicationService {

    List<DisplayManufacturerDto> findAll();

    DisplayManufacturerDto findById(Long id);

    DisplayManufacturerDto save(CreateManufacturerDto manufacturer);

    DisplayManufacturerDto update(Long id, CreateManufacturerDto manufacturer);

    void deleteById(Long id);
}