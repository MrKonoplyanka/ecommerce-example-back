package com.example.demo.usuario.domain.vo;

import com.example.demo.usuario.domain.exceptions.InvalidPasswordException;

import lombok.Getter;

@Getter
public class ContrasenaVO {

    private final String value;

    public ContrasenaVO(String value) {
        if (value == null || value.isEmpty()) {
            throw new InvalidPasswordException("La contraseña no puede estar vacía");
        }
        if (value.length() < 8) {
            throw new InvalidPasswordException("La contraseña debe tener al menos 8 caracteres");
        }
        if (value.length() > 64) {
            throw new InvalidPasswordException("La contraseña no puede superar los 64 caracteres");
        }
        if (!value.matches(".*[A-Za-z].*") || !value.matches(".*\\d.*")) {
            throw new InvalidPasswordException("La contraseña debe contener al menos una letra y un número");
        }
        this.value = value;
    }

    public ContrasenaVO actualizarContrasena(String nuevaContrasena) {
        return new ContrasenaVO(nuevaContrasena);
    }

    @Override
    public String toString() {
        return "****";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ContrasenaVO)) return false;
        ContrasenaVO that = (ContrasenaVO) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

