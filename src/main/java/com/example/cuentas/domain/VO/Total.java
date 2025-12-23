package com.example.cuentas.domain.VO;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Total {
    private final BigDecimal valor;

    private Total(BigDecimal valor) {
        this.valor = valor;
    }

    public static Total crearInicial(double valor) {
        return crearInicial(BigDecimal.valueOf(valor));
    }

    public static Total crearInicial(BigDecimal valor) {
        if (valor == null) throw new IllegalArgumentException("Total inválido: no puede ser nulo.");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Total inválido: el total inicial no puede ser menor que 0.");
        }
        return new Total(valor);
    }

    public Total actualizar(double valor) {
        return actualizar(BigDecimal.valueOf(valor));
    }

    public Total actualizar(BigDecimal valor) {
        if (valor == null) throw new IllegalArgumentException("Total inválido: no puede ser nulo.");
        return new Total(valor);
    }

    public double getValorDouble() {
        return valor.doubleValue();
    }

    public static Total desdeValor(BigDecimal valor) {
        return new Total(valor);
    }
}
