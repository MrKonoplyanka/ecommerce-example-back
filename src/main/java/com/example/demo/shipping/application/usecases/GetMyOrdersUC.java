package com.example.demo.shipping.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.shipping.domain.repositories.OrderRepository;
import com.example.demo.shipping.infrastructure.dtos.OrderDetailsResponse;
import com.example.demo.shipping.infrastructure.mappers.OrderMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetMyOrdersUC {

	private final OrderRepository orderRepository;
	private final OrderMapper orderMapper;

	public List<OrderDetailsResponse> execute(Long usuarioId) {
		return orderRepository.findByUsuarioIdOrderByCreatedAtDesc(usuarioId).stream().map(orderMapper::toDomain)
				.map(orderMapper::toResponse).toList();
	}
}
