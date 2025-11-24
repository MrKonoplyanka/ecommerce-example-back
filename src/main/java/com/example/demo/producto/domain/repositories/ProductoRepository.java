package com.example.demo.producto.domain.repositories;

import java.util.List;

import com.example.demo.producto.domain.models.ProductoPOJO;

public interface ProductoRepository {

	List<ProductoPOJO> findAll();
	
	ProductoPOJO getProductByNombre(String nombre);

}
