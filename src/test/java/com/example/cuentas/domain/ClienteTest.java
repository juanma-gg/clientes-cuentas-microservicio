package com.example.cuentas.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClienteTest {

    private static final String dniTest = "00000000Z";
    private static final String nombreTest = "nombre";
    private static final String apellido1Test = "apellido1";
    private static final String apellido2Test = "apellido2";

    @Test
    void clienteEsMayorDeEdadTrueTest() {
        LocalDate fechaNacimiento = LocalDate.now().minusYears(18);
        Cliente cliente = new Cliente(dniTest, nombreTest, apellido1Test, apellido2Test, fechaNacimiento);
        assertTrue(cliente.esMayorDeEdad());
    }

    @Test
    void clienteEsMayorDeEdadFalseTest() {
        LocalDate fechaNacimiento = LocalDate.now().minusYears(17);
        Cliente cliente = new Cliente(dniTest, nombreTest, apellido1Test, apellido2Test, fechaNacimiento);
        assertFalse(cliente.esMayorDeEdad());
    }
}
