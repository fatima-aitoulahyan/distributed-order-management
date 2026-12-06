package net.aitoulahyan.orderservice.evens;


import net.aitoulahyan.orderservice.enums.OrderStatus;

public record OrderStatusChangedEvent(String orderId, OrderStatus status) {}
