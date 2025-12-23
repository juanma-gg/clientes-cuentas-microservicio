package com.example.cuentas.domain.VO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TipoCuentaTest {

    @Test
    void tipoCuentaFromStringTest() {
        assertEquals(TipoCuenta.JUNIOR, TipoCuenta.fromString("JUNIOR"));
        assertEquals(TipoCuenta.JUNIOR, TipoCuenta.fromString("junior"));
        assertEquals(TipoCuenta.JUNIOR, TipoCuenta.fromString("Junior"));
        assertEquals(TipoCuenta.NORMAL, TipoCuenta.fromString("NORMAL"));
        assertEquals(TipoCuenta.PREMIUM, TipoCuenta.fromString("PREMIUM"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"INVALIDO", "PREMIUMX", "", "   "})
    void tipoCuentaFromStringInvalidosTest(String tipoInvalido) {
        assertThrows(IllegalArgumentException.class,
                () -> TipoCuenta.fromString(tipoInvalido));
    }

    @Test
    void tipoCuentaFromStringNullTest() {
        assertThrows(IllegalArgumentException.class,
                () -> TipoCuenta.fromString(null));
    }

    @Test
    void tipoCuentaGetValorTest() {
        assertEquals("JUNIOR", TipoCuenta.JUNIOR.getValor());
        assertEquals("NORMAL", TipoCuenta.NORMAL.getValor());
        assertEquals("PREMIUM", TipoCuenta.PREMIUM.getValor());
    }
}
