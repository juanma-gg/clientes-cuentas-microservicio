package com.example.cuentas.domain;

import com.example.cuentas.domain.VO.TipoCuenta;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CuentaBancariaTest {
    
    private static final String dniValido = "12345678A";

    private CuentaBancaria crearCuentaPremium() {
        return CuentaBancaria.crear(
                dniValido,
                "PREMIUM",
                150000.0
        );
    }
    private CuentaBancaria crearCuentaNormal() {
        return CuentaBancaria.crear(
                dniValido,
                "NORMAL",
                1500.0
        );
    }
    private CuentaBancaria crearCuentaJunior() {
        return CuentaBancaria.crear(
                dniValido,
                "JUNIOR",
                150.0
        );
    }

    @Test
    void crearCuentaPremiumTest() {
        CuentaBancaria cuenta = crearCuentaPremium();

        assertEquals(TipoCuenta.PREMIUM, cuenta.getTipoCuenta());
        assertTrue(cuenta.esCuentaPremium());
        assertFalse(cuenta.esCuentaNormal());
        assertFalse(cuenta.esCuentaJunior());
    }

    @Test
    void crearCuentaNormalTest() {
        CuentaBancaria cuenta = crearCuentaNormal();

        assertEquals(TipoCuenta.NORMAL, cuenta.getTipoCuenta());
        assertFalse(cuenta.esCuentaPremium());
        assertTrue(cuenta.esCuentaNormal());
        assertFalse(cuenta.esCuentaJunior());
    }

    @Test
    void crearCuentaJuniorTest() {
        CuentaBancaria cuenta = crearCuentaJunior();

        assertEquals(TipoCuenta.JUNIOR, cuenta.getTipoCuenta());
        assertFalse(cuenta.esCuentaPremium());
        assertFalse(cuenta.esCuentaNormal());
        assertTrue(cuenta.esCuentaJunior());
    }

    @Test
    void crearCuentaDniInvalidoTest() {
        assertThrows(IllegalArgumentException.class,
                () -> CuentaBancaria.crear("1234", "NORMAL", 1000.0));
    }

    @Test
    void crearCuentaTipoInvalidoTest() {
        assertThrows(IllegalArgumentException.class,
                () -> CuentaBancaria.crear(dniValido, "INVALIDO", 1000.0));
    }
    
    @Test
    void crearCuentaTotalNegativoTest() {
        assertThrows(IllegalArgumentException.class,
                () -> CuentaBancaria.crear(dniValido, "NORMAL", -0.01));
    }

    @Test
    void actualizarCuentaTotalPositivoTest() {
        double total = 1000.0;
        CuentaBancaria cuentaOriginal = crearCuentaNormal();
        CuentaBancaria cuentaActualizada = cuentaOriginal.actualizarTotal(total);

        assertNotSame(cuentaOriginal, cuentaActualizada);
        assertEquals(total, cuentaActualizada.getTotalValor());
        assertEquals(cuentaOriginal.getDniCliente(), cuentaActualizada.getDniCliente());
        assertEquals(cuentaOriginal.getTipoCuenta(), cuentaActualizada.getTipoCuenta());
    }

    @Test
    void actualizarCuentaTotalNegativoTest() {
        double total = -1000.0;
        CuentaBancaria cuentaOriginal = crearCuentaNormal();
        CuentaBancaria cuentaActualizada = cuentaOriginal.actualizarTotal(total);

        assertNotSame(cuentaOriginal, cuentaActualizada);
        assertEquals(total, cuentaActualizada.getTotalValor());
        assertEquals(cuentaOriginal.getDniCliente(), cuentaActualizada.getDniCliente());
        assertEquals(cuentaOriginal.getTipoCuenta(), cuentaActualizada.getTipoCuenta());
    }
}
