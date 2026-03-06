package com.example.demo.shipping.domain.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.shipping.infrastructure.entities.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {
	List<OrderEntity> findByUsuarioIdOrderByCreatedAtDesc(Long usuarioId);
}
