package com.example.demo.producto.infrastructure.entities;

import com.example.demo.producto.domain.models.ProductoPOJO;
import com.example.demo.producto.domain.vo.PrecioVO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Producto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_producto")
	private Long idProducto;

	@Column(nullable = false)
	private String nombre;

	@Column(nullable = false)
	private Float precio;

	public static ProductoEntity fromDomain(ProductoPOJO producto) {
		return new ProductoEntity(producto.getId(), producto.getNombre(), producto.getPrecio().getValue());
	}

	public ProductoPOJO toDomain() {
		return new ProductoPOJO(this.idProducto, this.nombre, new PrecioVO(this.precio));
	}

}
