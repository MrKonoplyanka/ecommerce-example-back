package com.example.demo.producto.infrastructure.repositories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.producto.domain.models.ProductoPOJO;
import com.example.demo.producto.domain.repositories.ProductoRepository;
import com.example.demo.producto.infrastructure.entities.ProductoEntity;

@Repository
public class ProductoAdapterRepository implements ProductoRepository {

	private final ProductoJPARepository productoJPARepository;

	public ProductoAdapterRepository(ProductoJPARepository productoJPARepository) {
		this.productoJPARepository = productoJPARepository;
	}

	@Override
	public List<ProductoPOJO> findAll() {
		List<ProductoEntity> productos = productoJPARepository.findAll();
		List<ProductoPOJO> productosMapped = new ArrayList<ProductoPOJO>();
		productos.forEach(producto -> {
			productosMapped.add(producto.toDomain());
		});
		return productosMapped;
	}

	@Override
	public ProductoPOJO getProductByNombre(String nombre) {
		return productoJPARepository.findByNombre(nombre).toDomain();
	}

}
