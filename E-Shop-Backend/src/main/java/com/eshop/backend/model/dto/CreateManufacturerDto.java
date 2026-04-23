package com.eshop.backend.model.dto;

import com.eshop.backend.model.domain.Manufacturer;

import java.util.List;
import java.util.stream.Collectors;

public record CreateManufacturerDto(String name, String address) {

    public Manufacturer toManufacturer() {
        return new Manufacturer(name, address);
    }

    public static CreateManufacturerDto from(Manufacturer manufacturer) {
        return new CreateManufacturerDto(
                manufacturer.getName(),
                manufacturer.getAddress()
        );
    }

    public static List<CreateManufacturerDto> from(List<Manufacturer> manufacturers) {
        return manufacturers.stream().map(CreateManufacturerDto::from).collect(Collectors.toList());
    }
}
