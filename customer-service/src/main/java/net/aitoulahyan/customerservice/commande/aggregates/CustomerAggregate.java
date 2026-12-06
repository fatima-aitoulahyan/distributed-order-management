package net.aitoulahyan.customerservice.commande.aggregates;

import net.aitoulahyan.customerservice.commande.commands.AddCustomerCommand;
import net.aitoulahyan.customerservice.evens.CustomerCretedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;

    private String name ;
    private String email;
    private String adresse;
    private String tele;

    public CustomerAggregate(){}

    @CommandHandler
    public CustomerAggregate(AddCustomerCommand command){
        if (command.getId() == null || command.getTele().isBlank())
            throw new IllegalArgumentException("ID obligatoire");

        if (command.getName() == null ||
                command.getName().isBlank() ||
                command.getName().length() < 2 ||
                command.getName().length() > 100)
            throw new IllegalArgumentException("Nom invalide");

        if (command.getEmail() == null ||
                !command.getEmail().matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new IllegalArgumentException("Email invalide");

        if (command.getAdresse() == null || command.getAdresse().isBlank())
            throw new IllegalArgumentException("Adresse obligatoire");

        if (command.getTele() == null || command.getTele().isBlank())
            throw new IllegalArgumentException("Téléphone obligatoire");

        System.out.println("===== COMMAND RECEIVED =====");
        System.out.println("ID: " + command.getId());
        System.out.println("Name: " + command.getName());

        // Tes validations...

        System.out.println("===== PUBLISHING EVENT =====");


        AggregateLifecycle.apply(
                new CustomerCretedEvent(
                        command.getId(),
                        command.getName(),
                        command.getEmail(),
                        command.getAdresse(),
                        command.getTele()

                )
        );

    }
    @EventSourcingHandler
    public void an(CustomerCretedEvent event){

        System.out.println("===== EVENT APPLIED =====");
        System.out.println("Customer ID: " + event.getIdCustomer());

        this.id= event.getIdCustomer();
        this.name= event.getName();
        this.adresse= event.getAdresse();
        this.email=event.getEmail();
        this.tele= event.getTele();
    }

}
