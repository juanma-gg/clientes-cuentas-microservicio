package com.example.cuentas.domain.VO;

import java.util.Objects;
import java.util.regex.Pattern;

public class Dni {
    private static final Pattern DNI_PATTERN = Pattern.compile("^[0-9]{8}[A-Z]$");
    private final String valor;

    public Dni(String valor) {
        validar(valor);
        this.valor = valor;
    }

    private void validar(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("DNI inválido: no puede estar vacío.");
        }

        if(!DNI_PATTERN.matcher(valor).matches()) {
            throw new IllegalArgumentException(
                    String.format("DNI inválido: '%s' no cumple el formato.", valor)
            );
        }
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dni dni = (Dni) o;
        return Objects.equals(valor, dni.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(valor);
    }
}
