package com.example.demo.shipping.application.commands;

import java.util.List;

public record ConfirmOrderCommand(
    Long userId,
    String shippingFullName,
    String shippingAddress,
    String shippingCity,
    String shippingPostalCode,
    List<OrderItemCommand> items
) {}
