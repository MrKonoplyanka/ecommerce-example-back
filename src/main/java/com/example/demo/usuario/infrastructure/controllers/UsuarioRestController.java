package com.example.demo.usuario.infrastructure.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.usuario.application.commands.RegistrarUsuarioCommand;
import com.example.demo.usuario.application.commands.handlers.RegistrarUsuarioHandler;
import com.example.demo.usuario.application.querys.LoginUsuarioQuery;
import com.example.demo.usuario.application.querys.handlers.LoginUsuarioHandler;
import com.example.demo.usuario.domain.models.UsuarioPOJO;
import com.example.demo.usuario.domain.vo.ContrasenaVO;

@RestController
public class UsuarioRestController {

	private final RegistrarUsuarioHandler registrarUsuarioHandler;

	private final LoginUsuarioHandler loginUsuarioHandler;

	public UsuarioRestController(RegistrarUsuarioHandler registrarUsuarioHandler, LoginUsuarioHandler loginUsuarioHandler) {
		this.registrarUsuarioHandler = registrarUsuarioHandler;
		this.loginUsuarioHandler = loginUsuarioHandler;
	}

	@GetMapping("/login/{usuario}/{contrasena}")
	public UsuarioPOJO loginUsuario(@PathVariable String usuario, @PathVariable ContrasenaVO contrasena) {
		LoginUsuarioQuery query = new LoginUsuarioQuery(usuario, contrasena);
		return loginUsuarioHandler.handle(query);
	}

	@PostMapping("/registro")
	public UsuarioPOJO registroUsuario(@RequestBody RegistrarUsuarioRequest request ) {
		RegistrarUsuarioCommand command = new RegistrarUsuarioCommand(request.usuario(), new ContrasenaVO(request.contrasena()));
		return registrarUsuarioHandler.handle(command);
	}
}
