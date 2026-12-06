package net.aitoulahyan.inventoryservice.commande.aggregates;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import net.aitoulahyan.inventoryservice.Enum.StatusProduct;
import net.aitoulahyan.inventoryservice.commande.commands.AddProductCommand;
import net.aitoulahyan.inventoryservice.evens.ProductCretedEvent;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

@Aggregate
public class ProductAggregate {
    @AggregateIdentifier
    private String id	;
    private String name	;
    private double price ;
    private Integer quantity ;
    private StatusProduct status ;
    private String categoryId;

    public ProductAggregate(){}

    @CommandHandler
    public ProductAggregate(AddProductCommand command){

        if (command.getPrice() < 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if (command.getQuantity() == null || command.getQuantity() < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }
        if (command.getCategoryId() == null || command.getCategoryId().isBlank()) {
            throw new IllegalArgumentException("Category ID is required");
        }
        AggregateLifecycle.apply(
                new ProductCretedEvent(
                        UUID.randomUUID().toString(),
                        command.getName(),
                        command.getPrice(),
                        command.getQuantity(),
                        command.getStatus(),
                        command.getCategoryId()
                )
        );
    }

    @EventSourcingHandler
    public void on(ProductCretedEvent event){
        this.id=event.getId();
        this.name=event.getName();
        this.categoryId=event.getCategoryId();
        this.price= event.getPrice();
        this.status=event.getStatus();
        this.quantity= event.getQuantity();
    }


}
