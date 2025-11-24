package com.example.demo.producto.domain.vo;

import lombok.Getter;

@Getter
public class PrecioVO {

    private final Float value;

    public PrecioVO(Float value) {
        if (value == null) {
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        if (value < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.value = value;
    }

    public PrecioVO actualizarPrecio(Float nuevoValor) {
        return new PrecioVO(nuevoValor);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PrecioVO)) return false;
        PrecioVO that = (PrecioVO) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

