package net.aitoulahyan.inventoryservice.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CategoryResponseDTO {
    private String id;
    private String name;
    private String description;
}
