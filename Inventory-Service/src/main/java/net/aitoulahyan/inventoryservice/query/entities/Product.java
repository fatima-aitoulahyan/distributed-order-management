package net.aitoulahyan.inventoryservice.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.aitoulahyan.inventoryservice.Enum.StatusProduct;

@Entity
@AllArgsConstructor @NoArgsConstructor @Builder
@Data
public class Product {
    @Id
    private String id	;
    private String name	;
    private double price ;
    private Integer quantity ;
    @Enumerated(EnumType.STRING)
    private StatusProduct status ;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

}
