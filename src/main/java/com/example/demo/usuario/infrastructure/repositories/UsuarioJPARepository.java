package com.example.demo.usuario.infrastructure.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.usuario.infrastructure.entities.UsuarioEntity;

@Repository
public interface UsuarioJPARepository extends JpaRepository<UsuarioEntity, Long>{

	Optional<UsuarioEntity> findByUsuario(String usuario);
}
