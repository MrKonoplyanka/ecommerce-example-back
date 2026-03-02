package com.example.demo.producto.infrastructure.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.producto.application.querys.GetAllProductsQuery;
import com.example.demo.producto.application.querys.handlers.GetAllProductsHandler;
import com.example.demo.producto.domain.models.ProductoPOJO;

@RestController
public class ProductoRestController {

	private final GetAllProductsHandler getAllProductsHandler;

	public ProductoRestController(GetAllProductsHandler getAllProductsHandler) {
		this.getAllProductsHandler = getAllProductsHandler;
	}

	@GetMapping("/products")
	public List<ProductoPOJO> getProducts() {
		return getAllProductsHandler.handle(new GetAllProductsQuery());
	}
}
