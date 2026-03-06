package com.example.demo.shipping.infrastructure.mappers;

import org.mapstruct.Mapper;

import com.example.demo.shipping.domain.models.OrderItemPOJO;
import com.example.demo.shipping.infrastructure.entities.OrderItemEntity;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

	OrderItemEntity toEntity(OrderItemPOJO order);

	OrderItemPOJO toDomain(OrderItemEntity order);
}
