package com.example.demo.shipping.infrastructure.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class OrderEntity {

	@Id
	@Column(name = "id", columnDefinition = "BINARY(16)")
	private UUID id;

	@Column(name = "usuario_id", nullable = false)
	private Long usuarioId; // cambia a UUID si tu usuario usa UUID

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	@Column(name = "shipping_full_name", nullable = false, length = 120)
	private String shippingFullName;

	@Column(name = "shipping_address", nullable = false, length = 200)
	private String shippingAddress;

	@Column(name = "shipping_city", nullable = false, length = 120)
	private String shippingCity;

	@Column(name = "shipping_postal_code", nullable = false, length = 10)
	private String shippingPostalCode;

	@Column(name = "total", nullable = false, precision = 12, scale = 2)
	private BigDecimal total;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItemEntity> items = new ArrayList<>();

	@PrePersist
	void prePersist() {
		if (this.id == null)
			this.id = UUID.randomUUID();
		if (this.createdAt == null)
			this.createdAt = Instant.now();
	}

	public void addItem(OrderItemEntity item) {
		item.setOrder(this);
		this.items.add(item);
	}

}