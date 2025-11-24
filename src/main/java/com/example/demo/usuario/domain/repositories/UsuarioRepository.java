package com.example.demo.usuario.domain.repositories;

import java.util.Optional;

import com.example.demo.usuario.domain.models.UsuarioPOJO;

public interface UsuarioRepository {
	
	Optional<UsuarioPOJO> findByUsuario(String usuario);
	UsuarioPOJO saveUsuario(String usuario, String contrasena);
}
