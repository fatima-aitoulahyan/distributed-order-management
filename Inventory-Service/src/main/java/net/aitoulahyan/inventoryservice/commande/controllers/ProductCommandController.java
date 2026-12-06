package net.aitoulahyan.inventoryservice.commande.controllers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.inventoryservice.commande.commands.AddProductCommand;
import net.aitoulahyan.inventoryservice.commande.dtos.AddProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/commands/products")
@RequiredArgsConstructor
public class ProductCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody AddProductRequestDTO request) {
        if (request.getCategoryId() == null || request.getCategoryId().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "categoryId is required"));
        }

        String productId = UUID.randomUUID().toString();

        AddProductCommand command = new AddProductCommand(
                productId,
                request.getName(),
                request.getPrice(),
                request.getQuantity(),
                request.getStatus(),
                request.getCategoryId()
        );

        String resultId = commandGateway.sendAndWait(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("id", resultId));
    }
}