package com.example.demo.shipping.infrastructure.controllers;

import java.math.BigDecimal;

public record OrderItemRequest(
        Long productId,
        String productName,
        BigDecimal unitPrice,
        int quantity,
        String imgUrl
) {}
