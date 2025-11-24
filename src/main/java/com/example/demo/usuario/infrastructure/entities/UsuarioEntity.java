package com.example.demo.usuario.infrastructure.entities;

import com.example.demo.usuario.domain.models.UsuarioPOJO;
import com.example.demo.usuario.domain.vo.ContrasenaVO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idUsuario;
 
	@Column(name = "usuario")
	private String usuario;

	@Column(name = "contrasena")
	private String contrasena;
	
	public UsuarioEntity(String usuario, String contrasena) {
		this.usuario = usuario;
		this.contrasena = contrasena;
	}

	public UsuarioPOJO toDomain() {
		return new UsuarioPOJO(this.idUsuario, this.usuario, new ContrasenaVO(this.contrasena));
	}
	
	public static UsuarioEntity fromDomain(UsuarioPOJO usuario) {
		return new UsuarioEntity(usuario.getId(), usuario.getUsuario(), usuario.getContrasena().getValue());
	}
}
