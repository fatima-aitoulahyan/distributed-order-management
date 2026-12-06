package net.aitoulahyan.orderservice.evens;

import net.aitoulahyan.orderservice.dtos.OrderLineDTO;
import net.aitoulahyan.orderservice.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(String orderId, String customerId, LocalDate orderDate,
                                LocalDate deliveryDate, String deliveryAddress, OrderStatus status,
                                List<OrderLineDTO> lines) {}