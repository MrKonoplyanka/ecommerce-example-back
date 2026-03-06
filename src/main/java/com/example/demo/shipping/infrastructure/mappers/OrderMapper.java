package com.example.demo.shipping.infrastructure.mappers;

import org.mapstruct.Mapper;

import com.example.demo.shipping.domain.models.OrderPOJO;
import com.example.demo.shipping.infrastructure.dtos.OrderDetailsResponse;
import com.example.demo.shipping.infrastructure.entities.OrderEntity;

@Mapper(componentModel = "spring")
public interface OrderMapper {

	OrderEntity toEntity(OrderPOJO order);
	
	OrderPOJO toDomain(OrderEntity orderEntity);
	
	OrderDetailsResponse toResponse(OrderPOJO orderPOJO);
}
