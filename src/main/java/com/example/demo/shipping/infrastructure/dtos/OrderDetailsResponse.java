package com.example.demo.shipping.infrastructure.dtos;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.example.demo.shipping.domain.models.OrderItemPOJO;
import com.example.demo.usuario.domain.models.UsuarioPOJO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailsResponse {
	private UUID id;
	private UsuarioPOJO usuario;
	private Instant createdAt;

	private String shippingFullName;
	private String shippingAddress;
	private String shippingCity;
	private String shippingPostalCode;

	private BigDecimal total;

	private List<OrderItemPOJO> items = new ArrayList<>();

	public OrderDetailsResponse(UsuarioPOJO usuario, Instant createdAt, String shippingFullName, String shippingAddress,
			String shippingCity, String shippingPostalCode, BigDecimal total, List<OrderItemPOJO> items) {
		super();
		this.usuario = usuario;
		this.createdAt = createdAt;
		this.shippingFullName = shippingFullName;
		this.shippingAddress = shippingAddress;
		this.shippingCity = shippingCity;
		this.shippingPostalCode = shippingPostalCode;
		this.total = total;
		this.items = items;
	}

}
