package net.aitoulahyan.customerservice.commande.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddCustomerCommand {
    //@TargetAggregateIdentifier indique à Axon que id contient l'identifiant de l'Aggregate concerné.
    @TargetAggregateIdentifier
    private String id;

    private String name;
    private String email;
    private String adresse;
    private String tele;
}
