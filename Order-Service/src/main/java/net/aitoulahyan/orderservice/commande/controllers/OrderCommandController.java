package net.aitoulahyan.orderservice.commande.controllers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.orderservice.commande.commands.ChangeOrderStatusCommand;
import net.aitoulahyan.orderservice.commande.commands.CreateOrderCommand;
import net.aitoulahyan.orderservice.dtos.OrderLineDTO;
import net.aitoulahyan.orderservice.enums.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@RequiredArgsConstructor
public class OrderCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> create(@RequestBody CreateOrderRequest r) {
        String id = UUID.randomUUID().toString();
        var lines = r.lines().stream().map(l -> new OrderLineDTO(UUID.randomUUID().toString(),
                l.productId(), l.quantity(), l.unitPrice(), l.discount())).toList();
        return commandGateway.send(new CreateOrderCommand(id, r.customerId(),
                r.orderDate(), r.deliveryDate(), r.deliveryAddress(), lines));
    }

    @PutMapping("/{id}/status/{target}")
    public CompletableFuture<Void> changeStatus(@PathVariable String id, @PathVariable OrderStatus target) {
        return commandGateway.send(new ChangeOrderStatusCommand(id, target));
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<String> handle(RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
record CreateOrderRequest(String customerId, LocalDate orderDate, LocalDate deliveryDate,
                          String deliveryAddress, List<OrderLineDTO> lines) {}
