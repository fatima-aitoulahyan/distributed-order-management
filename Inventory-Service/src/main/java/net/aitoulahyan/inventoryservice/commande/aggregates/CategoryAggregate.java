package net.aitoulahyan.inventoryservice.commande.aggregates;

import net.aitoulahyan.inventoryservice.commande.commands.AddCategoryCommand;
import net.aitoulahyan.inventoryservice.evens.CategoryCretedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CategoryAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String description;

    public CategoryAggregate(){}

    @CommandHandler
    public CategoryAggregate(AddCategoryCommand command){
        if (command.getName() == null || command.getName().isBlank()) {
            throw new IllegalArgumentException("Category name must not be blank");
        }

        AggregateLifecycle.apply(new CategoryCretedEvent(
                command.getId(),
                command.getName(),
                command.getDescription()

        ));
    }
    @EventSourcingHandler
    public void on(CategoryCretedEvent event){
        this.id=event.getCategory_id();
        this.name=event.getName();
        this.description=event.getDescription();
    }


}
