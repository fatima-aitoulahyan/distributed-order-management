package net.aitoulahyan.inventoryservice.evens;


import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aitoulahyan.inventoryservice.Enum.StatusProduct;
import net.aitoulahyan.inventoryservice.query.entities.Category;
@Getter
@AllArgsConstructor
public class ProductCretedEvent {
    private String id	;
    private String name	;
    private double price ;
    private Integer quantity ;
    private StatusProduct status ;
    private String categoryId;

}
