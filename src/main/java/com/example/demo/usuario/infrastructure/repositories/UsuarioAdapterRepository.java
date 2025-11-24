package com.example.demo.usuario.infrastructure.repositories;

import java.util.Optional;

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
    public Optional<UsuarioPOJO> findByUsuario(String usuario) {
        return usuarioJPARepository.findByUsuario(usuario)
                                   .map(UsuarioEntity::toDomain);
    }

	@Override
	public UsuarioPOJO saveUsuario(String usuario, String contrasena) {
		UsuarioEntity usuarioEntity = usuarioJPARepository.findByUsuario(usuario).orElse(null);
		if(null != usuarioEntity) {
			return null;
		}
		return usuarioJPARepository.save(new UsuarioEntity(usuario, contrasena)).toDomain();
	}

}
