package com.example.demo.producto.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.producto.domain.models.ProductoPOJO;
import com.example.demo.producto.domain.repositories.ProductoRepository;

@Service
public class RecuperarTodosLosProductosUC {

	private final ProductoRepository productoRepository;
	
	public RecuperarTodosLosProductosUC(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}
	
	public List<ProductoPOJO> execute() {
		return productoRepository.findAll();
	}
}
