package com.example.cuentas.domain.VO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class DniTest {

    private final String valorValido = "12345678A";
    private final String valorValido2 = "98765432B";

    @Test
    void dniValidoTest() {
        Dni dni = new Dni(valorValido);

        assertNotNull(dni);
        assertEquals(valorValido, dni.getValor());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1234567A",
            "123456789A",
            "ABCDEFGH1",
            "12345678a",
            "12345678",
            "",
            "         "
    })
    void dniInvalidoTest(String dniInvalido) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Dni(dniInvalido)
        );

        assertTrue(exception.getMessage().contains("DNI inválido"));
    }

    @Test
    void dniNullTest() {
        assertThrows(IllegalArgumentException.class,
                () -> new Dni(null));
    }

    @Test
    void dnisIgualesTest() {
        Dni dni1 = new Dni(valorValido);
        Dni dni2 = new Dni(valorValido);

        assertEquals(dni1, dni2);
        assertEquals(dni1.hashCode(), dni2.hashCode());
    }

    @Test
    void dnisDiferentesTest() {
        Dni dni1 = new Dni(valorValido);
        Dni dni2 = new Dni(valorValido2);

        assertNotEquals(dni1, dni2);
    }

    @Test
    void getValorTest() {
        Dni dni = new Dni(valorValido);

        assertEquals(valorValido, dni.getValor());
    }
}
