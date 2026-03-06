package com.example.demo.shipping.infrastructure.controllers;

import java.util.List;

import com.example.demo.shipping.application.commands.ConfirmOrderCommand;
import com.example.demo.shipping.application.commands.OrderItemCommand;

public record ConfirmOrderRequest(Long userId, String shippingFullName, String shippingAddress, String shippingCity,
		String shippingPostalCode, List<OrderItemRequest> items, String imgUrl) {

	public ConfirmOrderCommand toCommand() {
		return new ConfirmOrderCommand(userId, shippingFullName, shippingAddress, shippingCity, shippingPostalCode,
				items.stream()
						.map(i -> new OrderItemCommand(i.productId(), i.productName(), i.unitPrice(), i.quantity(), i.imgUrl()))
						.toList());
	}
}
