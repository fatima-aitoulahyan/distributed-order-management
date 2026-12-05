package net.aitoulahyan.inventoryservice.commande.controllers;

import net.aitoulahyan.inventoryservice.commande.commands.AddProductCommand;
import net.aitoulahyan.inventoryservice.query.entities.Product;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/commands/product")
public class ProductCommandController {
    @Autowired
    private CommandGateway commandGateway;

    @PostMapping("/add")
    public void NewProduct(@RequestBody Product product){
        commandGateway.send(
                new AddProductCommand(
                        UUID.randomUUID().toString(),
                        product.getName(),
                        product.getPrice(),
                        product.getQuantity(),
                        product.getStatus(),
                        product.getCategory()

                )
        );

    }
}
