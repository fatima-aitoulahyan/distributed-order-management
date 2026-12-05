package commande.aggregates;

import commande.commands.AddCustomerCommand;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;

    private String name ;
    private String emal;
    private String adresse;
    private String tele;

    public CustomerAggregate(){}

    @CommandHandler
    public CustomerAggregate(AddCustomerCommand addCustomerCommand){

    }

}
