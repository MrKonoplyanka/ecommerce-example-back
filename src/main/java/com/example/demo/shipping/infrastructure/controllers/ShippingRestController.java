package com.example.demo.shipping.infrastructure.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.shipping.application.commands.ConfirmOrderCommand;
import com.example.demo.shipping.application.usecases.ConfirmOrderUC;
import com.example.demo.shipping.application.usecases.GetMyOrdersUC;
import com.example.demo.shipping.application.usecases.GetOrderByIdUC;
import com.example.demo.shipping.infrastructure.dtos.OrderDetailsResponse;

@RestController
public class ShippingRestController {

	private final ConfirmOrderUC confirmOrderUC;
	private final GetOrderByIdUC getOrderByIdUC;
	private final GetMyOrdersUC getMyOrdersUC;

	public ShippingRestController(ConfirmOrderUC confirmOrderUC, GetOrderByIdUC getOrderByIdUC, GetMyOrdersUC getMyOrdersUC) {
		this.confirmOrderUC = confirmOrderUC;
		this.getOrderByIdUC = getOrderByIdUC;
		this.getMyOrdersUC = getMyOrdersUC;
	}

	@PostMapping("/confirmOrder")
	public UUID g(@RequestBody ConfirmOrderRequest request) {
		ConfirmOrderCommand command = request.toCommand();
		return confirmOrderUC.execute(command);
	}

	@GetMapping("/getOrderById/{id}")
	public OrderDetailsResponse getOrderById(@PathVariable UUID id) {
		return getOrderByIdUC.execute(id);
	}
	
	@GetMapping("/getMyOrders/{usuarioId}")
	public List<OrderDetailsResponse> getMyOrders(@PathVariable Long usuarioId ) {
		return getMyOrdersUC.execute(usuarioId);
	}
}
