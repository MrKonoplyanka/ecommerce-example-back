package com.example.demo.shipping.application.commands;

import java.math.BigDecimal;

public record OrderItemCommand(
	    Long productId,
	    String productName,
	    BigDecimal unitPrice,
	    int quantity,
	    String imgUrl
	) {}