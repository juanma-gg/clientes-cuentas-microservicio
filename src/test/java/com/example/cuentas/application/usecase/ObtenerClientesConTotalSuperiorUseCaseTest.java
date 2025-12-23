package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ObtenerClientesConTotalSuperiorUseCaseTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;

    @Mock
    private CuentaRepositoryPort cuentaRepository;

    private ObtenerClientesConTotalSuperiorUseCase obtenerClientesConTotalSuperiorUseCase;

    @BeforeEach
    void setUp() {
        obtenerClientesConTotalSuperiorUseCase = new ObtenerClientesConTotalSuperiorUseCase(clienteRepository, cuentaRepository);
    }

    @Test
    void findBySalarioSuperiorTest() {
        List<Cliente> clientes = crearClientesDePrueba();
        List<CuentaBancaria> cuentas = crearCuentasDePrueba();

        when(clienteRepository.findClientes()).thenReturn(clientes);
        when(cuentaRepository.findByDniCliente(anyString())).thenAnswer(invocationOnMock -> {
            String dniStr = invocationOnMock.getArgument(0);
            return cuentas.stream().filter(cuentaBancaria ->
                    cuentaBancaria.getDniCliente().getValor().equals(dniStr)).toList();
        });

        List<ClienteDTO> resultado = obtenerClientesConTotalSuperiorUseCase.ejecutar(100000.0);

        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().anyMatch(cuenta -> cuenta.getDni().getValor().equals("11111111A")));
        assertTrue(resultado.stream().anyMatch(cuenta -> cuenta.getDni().getValor().equals("55555555E")));

        verify(clienteRepository, times(1)).findClientes();
        verify(cuentaRepository, times(5)).findByDniCliente(anyString());
    }

    @Test
    void findBySalarioCeroTest() {
        List<Cliente> clientes = crearClientesDePrueba();
        List<CuentaBancaria> cuentas = crearCuentasDePrueba();

        when(clienteRepository.findClientes()).thenReturn(clientes);
        when(cuentaRepository.findByDniCliente(anyString())).thenAnswer(invocationOnMock -> {
            String dniStr = invocationOnMock.getArgument(0);
            return cuentas.stream().filter(cuentaBancaria ->
                    cuentaBancaria.getDniCliente().getValor().equals(dniStr)).toList();
        });

        List<ClienteDTO> resultado = obtenerClientesConTotalSuperiorUseCase.ejecutar(0.0);

        assertEquals(5, resultado.size());

        verify(clienteRepository, times(1)).findClientes();
        verify(cuentaRepository, times(5)).findByDniCliente(anyString());
    }

    @Test
    void findBySalarioNegativoTest() {
        List<Cliente> clientes = crearClientesDePrueba();
        List<CuentaBancaria> cuentas = crearCuentasDePrueba();

        when(clienteRepository.findClientes()).thenReturn(clientes);
        when(cuentaRepository.findByDniCliente(anyString())).thenAnswer(invocationOnMock -> {
            String dniStr = invocationOnMock.getArgument(0);
            return cuentas.stream().filter(cuentaBancaria ->
                    cuentaBancaria.getDniCliente().getValor().equals(dniStr)).toList();
        });

        List<ClienteDTO> resultado = obtenerClientesConTotalSuperiorUseCase.ejecutar(-400.0);

        assertEquals(5, resultado.size());
        assertTrue(resultado.stream().anyMatch(cuenta -> cuenta.getDni().getValor().equals("22222222B")));

        verify(clienteRepository, times(1)).findClientes();
        verify(cuentaRepository, times(5)).findByDniCliente(anyString());
    }

    private List<Cliente> crearClientesDePrueba() {
        return List.of(
                new Cliente("11111111A", "Juan", "Pérez", "López", LocalDate.of(1959, 9, 12)),
                new Cliente("22222222B", "Raúl", "Canales", "Rodríguez", LocalDate.of(1985, 3, 1)),
                new Cliente("33333333C", "Elena", "Ruiz", "Herrera", LocalDate.of(2010, 5, 10)),
                new Cliente("44444444D", "Raquel", "Ruiz", "Herrera", LocalDate.of(2002, 6, 21)),
                new Cliente("55555555E", "María", "Sánchez", "Torres", LocalDate.of(1999, 8, 8))
        );
    }

    private List<CuentaBancaria> crearCuentasDePrueba() {
        List<CuentaBancaria> cuentas = List.of(
                CuentaBancaria.crear("11111111A", "PREMIUM", 150000.0),
                CuentaBancaria.crear("11111111A", "NORMAL", 20000.0),
                CuentaBancaria.crear("22222222B", "NORMAL", 50000.0),
                CuentaBancaria.crear("22222222B", "JUNIOR", 300.0),
                CuentaBancaria.crear("33333333C", "JUNIOR", 300.0),
                CuentaBancaria.crear("44444444D", "NORMAL", 75000.0),
                CuentaBancaria.crear("55555555E", "PREMIUM", 120000.0)
        );

        cuentas.get(3).actualizarTotal(-300.0);

        return cuentas;
    }
}
