package com.example.cuentas.domain;

import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.domain.VO.Total;
import com.example.cuentas.domain.VO.TipoCuenta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CuentaBancaria {
    private Long id;
    private Dni dniCliente;
    private TipoCuenta tipoCuenta;
    private Total total;


    public static CuentaBancaria crear(String dniCliente, String tipoCuenta, double totalInicial) {
        return new CuentaBancaria(
                null,
                new Dni(dniCliente),
                TipoCuenta.fromString(tipoCuenta),
                Total.crearInicial(totalInicial)
        );
    }

    public CuentaBancaria actualizarTotal(double total) {
        return new CuentaBancaria(
                this.id,
                this.dniCliente,
                this.tipoCuenta,
                this.total.actualizar(total)
        );
    }

    public boolean esCuentaPremium() {
        return TipoCuenta.PREMIUM.equals(tipoCuenta);
    }

    public boolean esCuentaNormal() {
        return TipoCuenta.NORMAL.equals(tipoCuenta);
    }

    public boolean esCuentaJunior() {
        return TipoCuenta.JUNIOR.equals(tipoCuenta);
    }

    public double getTotalValor() {
        return total.getValorDouble();
    }

}
