package com.example.demo.usuario.infrastructure.repositories;

import org.springframework.stereotype.Repository;

import com.example.demo.usuario.domain.models.UsuarioPOJO;
import com.example.demo.usuario.domain.repositories.UsuarioRepository;
import com.example.demo.usuario.infrastructure.entities.UsuarioEntity;

@Repository
public class UsuarioAdapterRepository implements UsuarioRepository {

	private final UsuarioJPARepository usuarioJPARepository;

	public UsuarioAdapterRepository(UsuarioJPARepository usuarioJPARepository) {
		this.usuarioJPARepository = usuarioJPARepository;
	}

	@Override
	public UsuarioPOJO findUsuarioByUsuarioYContrasena(String usuario, String contrasena) {
		return usuarioJPARepository.findByUsuarioAndContrasena(usuario, contrasena).toDomain();
	}

	@Override
	public UsuarioPOJO saveUsuario(String usuario, String contrasena) {
		UsuarioEntity usuarioEntity = new UsuarioEntity(usuario, contrasena);
		return usuarioJPARepository.save(usuarioEntity).toDomain();
	}

}
