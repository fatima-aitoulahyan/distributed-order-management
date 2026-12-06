package net.aitoulahyan.inventoryservice.commande.commands;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aitoulahyan.inventoryservice.Enum.StatusProduct;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class AddProductCommand {
    @TargetAggregateIdentifier
    private String id	;

    private String name	;
    private double price ;
    private Integer quantity ;
    private StatusProduct status ;
    private String categoryId;

}
