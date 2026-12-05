package net.aitoulahyan.inventoryservice.commande.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AddCategoryRequestDTO {
    private String name;
    private String description;


}
