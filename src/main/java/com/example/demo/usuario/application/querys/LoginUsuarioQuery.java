package com.example.demo.usuario.application.querys;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginUsuarioQuery {
	private String usuario;
	private String contrasena;
}
