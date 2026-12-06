package net.aitoulahyan.orderservice.query.handlers;

import net.aitoulahyan.orderservice.evens.OrderCreatedEvent;
import net.aitoulahyan.orderservice.evens.OrderStatusChangedEvent;
import net.aitoulahyan.orderservice.query.entities.Order;
import net.aitoulahyan.orderservice.query.entities.OrderLine;
import net.aitoulahyan.orderservice.query.repository.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderEventHandler {
    @Autowired
    private  OrderRepository repo;

    @EventHandler
    public void on(OrderCreatedEvent e) {
        Order o = new Order();
        o.setId(e.orderId()); o.setCustomerId(e.customerId());
        o.setOrderDate(e.orderDate()); o.setDeliveryDate(e.deliveryDate());
        o.setDeliveryAddress(e.deliveryAddress()); o.setStatus(e.status());
        e.lines().forEach(l -> {
            var le = new OrderLine();
            le.setId(l.lineId()); le.setProductId(l.productId());
            le.setQuantity(l.quantity()); le.setUnitPrice(l.unitPrice());
            le.setDiscount(l.discount()); le.setOrder(o);
            o.getLines().add(le);
        });
        repo.save(o);
    }

    @EventHandler
    public void on(OrderStatusChangedEvent e) {
        repo.findById(e.orderId()).ifPresent(o -> { o.setStatus(e.status()); repo.save(o); });
    }
}
