package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ObtenerMayoresDeEdadUseCaseTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;
    @Mock
    private CuentaRepositoryPort cuentaRepository;

    private ObtenerMayoresDeEdadUseCase obtenerMayoresDeEdadUseCase;

    @BeforeEach
    void setUp() {
        obtenerMayoresDeEdadUseCase = new ObtenerMayoresDeEdadUseCase(clienteRepository, cuentaRepository);
    }

    @Test
    void findAllClientesMayoresDeEdadTest() {
        List<Cliente> clientes = crearClientesDePrueba();

        when(clienteRepository.findClientes()).thenReturn(clientes);

        List<ClienteDTO> resultado = obtenerMayoresDeEdadUseCase.ejecutar();

        assertEquals(4, resultado.size());
        assertTrue(resultado.stream().allMatch(clienteDTO -> {
            LocalDate fechaNacimento = clienteDTO.getFechaNacimiento();
            int edad = Period.between(fechaNacimento, LocalDate.now()).getYears();
            return edad >= 18;
        }));

        verify(clienteRepository, times(1)).findClientes();
        verify(cuentaRepository, times(clientes.size() - 1)).findByDniCliente(anyString());
    }

    @Test
    void findAllClientesMayoresDeEdadVacioTest() {
        when(clienteRepository.findClientes()).thenReturn(List.of());

        List<ClienteDTO> resultado = obtenerMayoresDeEdadUseCase.ejecutar();

        assertTrue(resultado.isEmpty());
        verify(clienteRepository, times(1)).findClientes();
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
}
