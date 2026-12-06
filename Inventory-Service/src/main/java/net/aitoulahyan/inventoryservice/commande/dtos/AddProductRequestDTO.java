package net.aitoulahyan.inventoryservice.commande.dtos;

import lombok.Data;
import net.aitoulahyan.inventoryservice.Enum.StatusProduct;

@Data
public class AddProductRequestDTO {
    private String name;
    private double price;
    private Integer quantity;
    private StatusProduct status;
    private String categoryId;
}