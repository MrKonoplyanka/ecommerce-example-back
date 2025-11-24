package com.example.demo.usuario.application.commands;

import com.example.demo.usuario.domain.vo.ContrasenaVO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

 
@Setter
@Getter
@AllArgsConstructor
public class RegistrarUsuarioCommand {

	private String usuario;
	private ContrasenaVO contrasena;
	
}
