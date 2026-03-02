package com.example.demo.producto.application.querys.handlers;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.producto.application.querys.GetAllProductsQuery;
import com.example.demo.producto.domain.models.ProductoPOJO;
import com.example.demo.producto.domain.repositories.ProductoRepository;

@Service
public class GetAllProductsHandler {

	private final ProductoRepository productoRepository;

	public GetAllProductsHandler(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}

	public List<ProductoPOJO> handle(GetAllProductsQuery query) {
		return productoRepository.findAll();
	}
}
