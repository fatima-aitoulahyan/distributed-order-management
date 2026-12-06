package net.aitoulahyan.orderservice.query.controllers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.orderservice.query.entities.Order;
import net.aitoulahyan.orderservice.query.queries.GetAllOrdersQuery;
import net.aitoulahyan.orderservice.query.queries.GetOrderByIdQuery;
import net.aitoulahyan.orderservice.query.queries.GetOrdersByCustomerQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders") @RequiredArgsConstructor
public class OrderQueryController {
    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Order>> all() {
        return queryGateway.query(new GetAllOrdersQuery(), ResponseTypes.multipleInstancesOf(Order.class));
    }
    @GetMapping("/{id}")
    public CompletableFuture<Order> byId(@PathVariable String id) {
        return queryGateway.query(new GetOrderByIdQuery(id), ResponseTypes.instanceOf(Order.class));
    }
    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<Order>> byCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(Order.class));
    }
}
