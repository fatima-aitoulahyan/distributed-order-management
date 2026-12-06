package net.aitoulahyan.orderservice.query.handlers;

import net.aitoulahyan.orderservice.query.entities.Order;
import net.aitoulahyan.orderservice.query.queries.GetAllOrdersQuery;
import net.aitoulahyan.orderservice.query.queries.GetOrderByIdQuery;
import net.aitoulahyan.orderservice.query.queries.GetOrdersByCustomerQuery;
import net.aitoulahyan.orderservice.query.repository.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.NoSuchElementException;
@Component

public class OrderQueryHandler {
    @Autowired
    private OrderRepository repo;
    @QueryHandler
    public List<Order> handle(GetAllOrdersQuery q) { return repo.findAll(); }
    @QueryHandler public Order handle(GetOrderByIdQuery q) {
        return repo.findById(q.orderId()).orElseThrow(() -> new NoSuchElementException("Commande introuvable"));
    }
    @QueryHandler public List<Order> handle(GetOrdersByCustomerQuery q) { return repo.findByCustomerId(q.customerId()); }
}
