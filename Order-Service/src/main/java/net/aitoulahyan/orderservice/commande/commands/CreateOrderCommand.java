package net.aitoulahyan.orderservice.commande.commands;

import net.aitoulahyan.orderservice.dtos.OrderLineDTO;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderCommand(String orderId, String customerId, LocalDate orderDate,
                                 LocalDate deliveryDate, String deliveryAddress, List<OrderLineDTO> lines) {}