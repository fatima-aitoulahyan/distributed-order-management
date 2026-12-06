package net.aitoulahyan.customerservice.commande.controllers;

import net.aitoulahyan.customerservice.commande.commands.AddCustomerCommand;
import net.aitoulahyan.customerservice.commande.dtos.AddCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customer")
public class CustomerCommandController {
    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private EventStore eventStore;

    @PostMapping("/add")
    public CompletableFuture<Void> addCustomer(
            @RequestBody AddCustomerRequestDTO request) {

        AddCustomerCommand command = new AddCustomerCommand(
                UUID.randomUUID().toString(),
                request.getName(),
                request.getEmail(),
                request.getAdresse(),
                request.getTele()
        );

        return commandGateway.send(command);
    }

}
