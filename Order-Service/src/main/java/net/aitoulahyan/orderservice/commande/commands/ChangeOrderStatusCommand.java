package net.aitoulahyan.orderservice.commande.commands;

import net.aitoulahyan.orderservice.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ChangeOrderStatusCommand(@TargetAggregateIdentifier String orderId, OrderStatus target) {}
