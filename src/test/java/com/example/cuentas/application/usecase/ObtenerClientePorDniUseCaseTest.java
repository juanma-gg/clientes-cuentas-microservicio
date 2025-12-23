package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.VO.Dni;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ObtenerClientePorDniUseCaseTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;
    @Mock
    private CuentaRepositoryPort cuentaRepository;

    private ObtenerClientePorDniUseCase obtenerClientePorDniUseCase;

    @BeforeEach
    void setUp() {
        this.obtenerClientePorDniUseCase = new ObtenerClientePorDniUseCase(clienteRepository, cuentaRepository);
    }

    @Test
    void findByDniTest() {
        String dniStr = "11111111A";
        Dni dni = new Dni(dniStr);
        Cliente clienteEsperado = new Cliente(dniStr, "Juan", "Pérez", "López", LocalDate.of(1959, 9, 12));

        when(clienteRepository.findByDni(dni)).thenReturn(Optional.of(clienteEsperado));

        Optional<ClienteDTO> resultado = obtenerClientePorDniUseCase.ejecutar(dniStr);

        assertTrue(resultado.isPresent());
        assertEquals("11111111A", resultado.get().getDni().getValor());

        verify(clienteRepository, times(1)).findByDni(dni);
    }

    @Test
    void findByDniInexistenteTest() {
        String dniStr = "99999999Z";
        Dni dni = new Dni(dniStr);

        when(clienteRepository.findByDni(dni)).thenReturn(Optional.empty());

        Optional<ClienteDTO> resultado = obtenerClientePorDniUseCase.ejecutar(dniStr);

        assertTrue(resultado.isEmpty());
        verify(clienteRepository, times(1)).findByDni(dni);
    }

    @Test
    void findByDniInvalidoTest() {
        String dniInvalido = "123";

        assertThrows(IllegalArgumentException.class,
                () -> obtenerClientePorDniUseCase.ejecutar(dniInvalido));

        verify(clienteRepository, never()).findByDni(any());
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
