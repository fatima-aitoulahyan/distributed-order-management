package net.aitoulahyan.inventoryservice.commande.controllers;

import net.aitoulahyan.inventoryservice.commande.commands.AddCategoryCommand;
import net.aitoulahyan.inventoryservice.commande.dtos.AddCategoryRequestDTO;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/commands/category")
public class CategoryCommandController {
    @Autowired
    private CommandGateway commandGateway;

    @PostMapping("/add")
    public void addCategory(@RequestBody AddCategoryRequestDTO addCategoryRequestDTO){
        commandGateway.send(new AddCategoryCommand(
                UUID.randomUUID().toString(),
                addCategoryRequestDTO.getName(),
                addCategoryRequestDTO.getDescription()
        ));
    }
}
