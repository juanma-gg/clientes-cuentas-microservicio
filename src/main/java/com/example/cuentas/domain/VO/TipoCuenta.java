package com.example.cuentas.domain.VO;

import java.util.Arrays;

public enum TipoCuenta {
    PREMIUM("PREMIUM"),
    NORMAL("NORMAL"),
    JUNIOR("JUNIOR");

    private final String valor;

    TipoCuenta(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public static TipoCuenta fromString(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El tipo de cuenta no puede ser nulo.");
        }

        return Arrays.stream(values())
                .filter(tipo -> tipo.valor.equalsIgnoreCase(valor.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(String.format(
                                "Tipo de cuenta inválido: '%s'. Valores válidos: %s",
                                valor.trim(), Arrays.toString(values()))));
    }
}
