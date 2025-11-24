package com.example.demo.usuario.application.commands.handlers;

import org.springframework.stereotype.Service;

import com.example.demo.usuario.application.commands.RegistrarUsuarioCommand;
import com.example.demo.usuario.domain.models.UsuarioPOJO;
import com.example.demo.usuario.domain.repositories.UsuarioRepository;

@Service
public class RegistrarUsuarioHandler {

	private final UsuarioRepository usuarioRepository;

	public RegistrarUsuarioHandler(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public UsuarioPOJO handle(RegistrarUsuarioCommand command) {
		return usuarioRepository.saveUsuario(command.getUsuario(), command.getContrasena().getValue());
	}
}
