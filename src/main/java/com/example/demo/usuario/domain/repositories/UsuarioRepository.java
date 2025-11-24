package com.example.demo.usuario.domain.repositories;

import com.example.demo.usuario.domain.models.UsuarioPOJO;

public interface UsuarioRepository {
	
	UsuarioPOJO findUsuarioByUsuarioYContrasena(String usuario, String contrasena);
	UsuarioPOJO saveUsuario(String usuario, String contrasena);
}
