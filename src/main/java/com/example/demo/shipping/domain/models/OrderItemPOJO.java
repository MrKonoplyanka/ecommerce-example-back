package com.example.demo.shipping.domain.models;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemPOJO {
	private Long productoId;
	private String productName;
	private BigDecimal unitPrice;
	private int quantity;
	private BigDecimal lineTotal;
	private String imgUrl;

	public OrderItemPOJO(Long productoId, String productName, BigDecimal unitPrice, int quantity, String imgUrl) {
		this.productoId = productoId;
		this.productName = productName;
		this.unitPrice = unitPrice;
		this.quantity = quantity;
		this.imgUrl = imgUrl;
		this.lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
	}
}
