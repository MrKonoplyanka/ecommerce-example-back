package com.example.demo.producto.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.producto.infrastructure.entities.ProductoEntity;

@Repository
public interface ProductoJPARepository extends JpaRepository<ProductoEntity, Long>{
	ProductoEntity findByNombre(String nombre);
}
