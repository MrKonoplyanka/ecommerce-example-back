package com.example.demo.producto.application.usecases;

import org.springframework.stereotype.Service;

import com.example.demo.producto.domain.models.ProductoPOJO;
import com.example.demo.producto.domain.repositories.ProductoRepository;

@Service
public class ConsultarProductoDetalladoUC {
	
	private final ProductoRepository productoRepository;
	
	public ConsultarProductoDetalladoUC(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}
	
	public ProductoPOJO execute(String nombre) {
		return productoRepository.getProductByNombre(nombre);
	}
	
}
