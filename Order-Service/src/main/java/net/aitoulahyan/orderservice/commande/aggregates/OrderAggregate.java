package net.aitoulahyan.orderservice.commande.aggregates;

import lombok.NoArgsConstructor;
import net.aitoulahyan.orderservice.commande.commands.ChangeOrderStatusCommand;
import net.aitoulahyan.orderservice.commande.commands.CreateOrderCommand;
import net.aitoulahyan.orderservice.enums.OrderStatus;
import net.aitoulahyan.orderservice.evens.OrderCreatedEvent;
import net.aitoulahyan.orderservice.evens.OrderStatusChangedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Map;
import java.util.Set;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;
    private OrderStatus status;

    private static final Map<OrderStatus, Set<OrderStatus>> ALLOWED = Map.of(
            OrderStatus.CREATED,        Set.of(OrderStatus.ACTIVATED, OrderStatus.ABANDONED),
            OrderStatus.ACTIVATED,      Set.of(OrderStatus.IN_PREPARATION, OrderStatus.ABANDONED),
            OrderStatus.IN_PREPARATION, Set.of(OrderStatus.SHIPPED),
            OrderStatus.SHIPPED,        Set.of(OrderStatus.DELIVERED));

    @CommandHandler
    public OrderAggregate(CreateOrderCommand c) {
        if (c.lines() == null || c.lines().isEmpty())
            throw new IllegalArgumentException("Une commande doit avoir au moins une ligne");
        if (c.deliveryDate().isBefore(c.orderDate()))
            throw new IllegalArgumentException("Date de livraison antérieure à la date de commande");
        c.lines().forEach(l -> {
            if (l.quantity() <= 0 || l.unitPrice() < 0)
                throw new IllegalArgumentException("Ligne invalide : " + l.lineId());
        });
        AggregateLifecycle.apply(new OrderCreatedEvent(c.orderId(), c.customerId(), c.orderDate(),
                c.deliveryDate(), c.deliveryAddress(), OrderStatus.CREATED, c.lines()));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent e) { this.orderId = e.orderId(); this.status = e.status(); }

    @CommandHandler
    public void handle(ChangeOrderStatusCommand c) {
        if (!ALLOWED.getOrDefault(status, Set.of()).contains(c.target()))
            throw new IllegalStateException(status + " → " + c.target() + " interdit");
        AggregateLifecycle.apply(new OrderStatusChangedEvent(orderId, c.target()));
    }

    @EventSourcingHandler
    public void on(OrderStatusChangedEvent e) { this.status = e.status(); }
}
