package com.example.demo.producto.domain.models;

import com.example.demo.producto.domain.vo.PrecioVO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductoPOJO {
	private Long id;
	private String nombre;
	private PrecioVO precio;
	private String description;
	private String imageUrl;
	private boolean available;
}
