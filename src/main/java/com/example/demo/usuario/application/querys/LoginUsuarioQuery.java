package com.example.demo.usuario.application.querys;

import com.example.demo.usuario.domain.vo.ContrasenaVO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginUsuarioQuery {
	private String usuario;
	private ContrasenaVO contrasena;
}
