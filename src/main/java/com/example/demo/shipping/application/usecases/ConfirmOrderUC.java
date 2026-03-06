package com.example.demo.shipping.application.usecases;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.shipping.application.commands.ConfirmOrderCommand;
import com.example.demo.shipping.domain.models.OrderItemPOJO;
import com.example.demo.shipping.domain.models.OrderPOJO;
import com.example.demo.shipping.domain.repositories.OrderRepository;
import com.example.demo.shipping.infrastructure.entities.OrderEntity;
import com.example.demo.shipping.infrastructure.mappers.OrderMapper;

@Service
public class ConfirmOrderUC {

	private final OrderRepository orderRepository;
	private final OrderMapper orderMapper;

	public ConfirmOrderUC(OrderRepository orderRepository, OrderMapper orderMapper) {
		this.orderRepository = orderRepository;
		this.orderMapper = orderMapper;
	}

	public UUID execute(ConfirmOrderCommand command) {
		OrderPOJO order = new OrderPOJO(UUID.randomUUID(), command.userId(), Instant.now(), command.shippingFullName(),
				command.shippingAddress(), command.shippingCity(), command.shippingPostalCode(), BigDecimal.ZERO,
				new ArrayList<>());

		command.items().forEach(
				i -> order.addItem(new OrderItemPOJO(i.productId(), i.productName(), i.unitPrice(), i.quantity(), i.imgUrl())));
		OrderEntity entity = orderMapper.toEntity(order);
		var items = new ArrayList<>(entity.getItems());
		entity.getItems().clear();
		items.forEach(entity::addItem);
		orderRepository.save(entity);
		return order.getId();
	}

}
