package net.aitoulahyan.orderservice.dtos;

public record OrderLineDTO(String lineId, String productId, int quantity,
                           double unitPrice, double discount) {}
