package com.example.demo.producto.domain.models;

import com.example.demo.producto.domain.vo.PrecioVO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoPOJO {
	private Long id;
	private String nombre;
	private PrecioVO precio;
}
