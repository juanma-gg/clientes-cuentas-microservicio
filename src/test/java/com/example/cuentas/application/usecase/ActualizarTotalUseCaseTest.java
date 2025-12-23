package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.CuentaBancaria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ActualizarTotalUseCaseTest {

    @Mock
    private CuentaRepositoryPort cuentaRepositoryPort;

    private ActualizarTotalUseCase actualizarTotalUseCase;

    @BeforeEach
    void setUp() {
        actualizarTotalUseCase = new ActualizarTotalUseCase(cuentaRepositoryPort);
    }

    @Test
    void actualizarTotalValorPositivoTest() {
        Long idCuenta = 1L;
        double nuevoTotal = 3000.0;

        CuentaBancaria cuentaBancaria = CuentaBancaria.crear("11111111A", "NORMAL", 1000.0);

        when(cuentaRepositoryPort.findCuentaById(idCuenta)).thenReturn(Optional.of(cuentaBancaria));

        CuentaBancaria cuentaActualizada = cuentaBancaria.actualizarTotal(nuevoTotal);
        when(cuentaRepositoryPort.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuentaActualizada);

        Optional<CuentaDTO> resultado = actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotal);

        assertTrue(resultado.isPresent());
        assertEquals(nuevoTotal, resultado.get().getTotal());
        assertEquals("11111111A", resultado.get().getDniCliente());
        assertEquals("NORMAL", resultado.get().getTipoCuenta());

        verify(cuentaRepositoryPort, times(1)).findCuentaById(idCuenta);
        verify(cuentaRepositoryPort, times(1)).insertCuenta(any(CuentaBancaria.class));
    }

    @Test
    void actualizarTotalValorNegativoTest() {
        Long idCuenta = 1L;
        double nuevoTotalNegativo = -3000.0;

        CuentaBancaria cuenta = CuentaBancaria.crear("11111111A", "NORMAL", 1000.0);

        when(cuentaRepositoryPort.findCuentaById(idCuenta)).thenReturn(Optional.of(cuenta));

        CuentaBancaria cuentaActualizada = cuenta.actualizarTotal(nuevoTotalNegativo);
        when(cuentaRepositoryPort.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuentaActualizada);

        Optional<CuentaDTO> resultado = actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotalNegativo);

        assertTrue(resultado.isPresent());
        assertEquals(nuevoTotalNegativo, resultado.get().getTotal());

        verify(cuentaRepositoryPort, times(1)).findCuentaById(idCuenta);
        verify(cuentaRepositoryPort, times(1)).insertCuenta(any(CuentaBancaria.class));
    }

    @Test
    void actualizarTotalCuentaInexistenteTest() {
        Long idCuentaInexistente = 999L;
        double nuevoTotal = 1000.0;

        when(cuentaRepositoryPort.findCuentaById(idCuentaInexistente)).thenReturn(Optional.empty());

        Optional<CuentaDTO> resultado = actualizarTotalUseCase.ejecutar(idCuentaInexistente, nuevoTotal);

        assertTrue(resultado.isEmpty());

        verify(cuentaRepositoryPort, times(1)).findCuentaById(idCuentaInexistente);
        verify(cuentaRepositoryPort, never()).insertCuenta(any(CuentaBancaria.class));
    }

    @Test
    void actualizarTotalCuentaNullTest() {
        Long idCuentaNulo = null;
        double nuevoTotal = 1000.0;

        assertThrows(IllegalArgumentException.class,
                () -> actualizarTotalUseCase.ejecutar(idCuentaNulo, nuevoTotal));

        verify(cuentaRepositoryPort, never()).findCuentaById(any());
        verify(cuentaRepositoryPort, never()).insertCuenta(any());
    }

    @Test
    void actualizarTotalMismoValorTest() {
        Long idCuenta = 1L;
        double mismoTotal = 1000.0;

        CuentaBancaria cuenta = CuentaBancaria.crear("11111111A", "NORMAL", 1000.0);

        when(cuentaRepositoryPort.findCuentaById(idCuenta)).thenReturn(Optional.of(cuenta));

        when(cuentaRepositoryPort.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuenta);

        Optional<CuentaDTO> resultado = actualizarTotalUseCase.ejecutar(idCuenta, mismoTotal);

        assertTrue(resultado.isPresent());
        assertEquals(mismoTotal, resultado.get().getTotal());

        verify(cuentaRepositoryPort, times(1)).findCuentaById(idCuenta);
        verify(cuentaRepositoryPort, times(1)).insertCuenta(any(CuentaBancaria.class));
    }
}
