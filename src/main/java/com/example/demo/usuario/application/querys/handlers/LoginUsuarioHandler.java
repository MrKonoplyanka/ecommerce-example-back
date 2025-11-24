package com.example.demo.usuario.application.querys.handlers;

import org.springframework.stereotype.Service;

import com.example.demo.usuario.application.querys.LoginUsuarioQuery;
import com.example.demo.usuario.domain.exceptions.InvalidPasswordException;
import com.example.demo.usuario.domain.models.UsuarioPOJO;
import com.example.demo.usuario.domain.repositories.UsuarioRepository;

@Service
public class LoginUsuarioHandler {

	private final UsuarioRepository usuarioRepository;

	public LoginUsuarioHandler(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public UsuarioPOJO handle(LoginUsuarioQuery query) {
        UsuarioPOJO usuario = usuarioRepository.findByUsuario(query.getUsuario())
                .orElseThrow(() -> new InvalidPasswordException("Usuario o contraseña incorrectos"));
        if (!usuario.getContrasena().equals(query.getContrasena())) {
            throw new InvalidPasswordException("Usuario o contraseña incorrectos");
        }
        
        return usuario;
	}
}
