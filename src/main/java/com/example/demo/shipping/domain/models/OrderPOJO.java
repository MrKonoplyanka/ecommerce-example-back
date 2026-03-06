package com.example.demo.shipping.domain.models;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderPOJO {

	private UUID id;
	private Long usuarioId;
	private Instant createdAt;

	private String shippingFullName;
	private String shippingAddress;
	private String shippingCity;
	private String shippingPostalCode;

	private BigDecimal total;

	private List<OrderItemPOJO> items = new ArrayList<>();

	public OrderPOJO(Long usuarioId, Instant createdAt, String shippingFullName, String shippingAddress,
			String shippingCity, String shippingPostalCode, BigDecimal total, List<OrderItemPOJO> items) {
		super();
		this.usuarioId = usuarioId;
		this.createdAt = createdAt;
		this.shippingFullName = shippingFullName;
		this.shippingAddress = shippingAddress;
		this.shippingCity = shippingCity;
		this.shippingPostalCode = shippingPostalCode;
		this.total = total;
		this.items = items;
	}

	public void addItem(OrderItemPOJO item) {
		items.add(item);
		recalculateTotal();
	}

	private void recalculateTotal() {
		this.total = items.stream().map(OrderItemPOJO::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

}
