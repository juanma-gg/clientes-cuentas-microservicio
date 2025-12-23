package com.example.cuentas.domain.VO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class TotalTest {

    @Test
    void crearTotalInicialPositivoTest() {
        double valor = 1000.0;
        Total total = Total.crearInicial(valor);

        assertNotNull(total);
        assertEquals(valor, total.getValorDouble());
        assertEquals(BigDecimal.valueOf(valor), total.getValor());
    }

    @Test
    void crearTotalInicialCeroTest() {
        double valor = 0.0;
        Total total = Total.crearInicial(valor);

        assertNotNull(total);
        assertEquals(valor, total.getValorDouble());
        assertEquals(BigDecimal.valueOf(valor), total.getValor());
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, -1000.0})
    void crearTotalInicialNegativoTest(double valorNegativo) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Total.crearInicial(valorNegativo));

        assertTrue(exception.getMessage().contains("menor que 0"));
    }

    @Test
    void crearTotalInicialBigDecimalTest() {
        BigDecimal valor = new BigDecimal("1000.0");
        Total total = Total.crearInicial(valor);

        assertEquals(valor, total.getValor());
        assertEquals(1000.0, total.getValorDouble());
    }

    @Test
    void actualizarTotalPositivoTest() {
        double valor = 100.0;
        double valorActualizado = 150.0;
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorActualizado);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

    @Test
    void actualizarTotalCeroTest() {
        double valor = 100.0;
        double valorActualizado = 0.0;
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorActualizado);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

    @Test
    void actualizarTotalNegativoTest() {
        double valor = 100.0;
        double valorActualizado = -100.0;
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorActualizado);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

    @Test
    void actualizarTotalBigDecimalPositivoTest() {
        double valor = 100.0;
        double valorActualizado = 150.0;
        BigDecimal valorBigDecimal = BigDecimal.valueOf(valorActualizado);
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorBigDecimal);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

    @Test
    void actualizarTotalBigDecimalCeroTest() {
        double valor = 100.0;
        double valorActualizado = 0.0;
        BigDecimal valorBigDecimal = BigDecimal.valueOf(valorActualizado);
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorBigDecimal);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

    @Test
    void actualizarTotalBigDecimalNegativoTest() {
        double valor = 100.0;
        double valorActualizado = -150.0;
        BigDecimal valorBigDecimal = BigDecimal.valueOf(valorActualizado);
        Total total = Total.crearInicial(valor);
        Total totalActualizado = total.actualizar(valorBigDecimal);

        assertNotNull(totalActualizado);
        assertEquals(valorActualizado, totalActualizado.getValorDouble());
    }

}
