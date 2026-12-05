package net.aitoulahyan.inventoryservice.commande.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
@Getter @AllArgsConstructor
public class AddCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String description;
}
