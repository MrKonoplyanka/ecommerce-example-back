package com.example.demo.shipping.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.shipping.domain.models.OrderPOJO;
import com.example.demo.shipping.domain.repositories.OrderRepository;
import com.example.demo.shipping.infrastructure.dtos.OrderDetailsResponse;
import com.example.demo.shipping.infrastructure.entities.OrderEntity;
import com.example.demo.shipping.infrastructure.mappers.OrderMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetOrderByIdUC {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderDetailsResponse execute(UUID orderId) {

        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        OrderPOJO orderPOJO = orderMapper.toDomain(order);
       
        return orderMapper.toResponse(orderPOJO);
    }
}