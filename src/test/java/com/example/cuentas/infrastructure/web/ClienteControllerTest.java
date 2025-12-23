package com.example.cuentas.infrastructure.web;

import com.example.cuentas.api.model.ClienteResponse;
import com.example.cuentas.api.model.CuentaResponse;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.usecase.ObtenerClientePorDniUseCase;
import com.example.cuentas.application.usecase.ObtenerClientesConTotalSuperiorUseCase;
import com.example.cuentas.application.usecase.ObtenerClientesUseCase;
import com.example.cuentas.application.usecase.ObtenerMayoresDeEdadUseCase;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.mappers.response.ClienteResponseMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

public class ClienteControllerTest {
    @Mock
    private ObtenerClientesUseCase obtenerClientesUseCase;
    @Mock
    private ObtenerMayoresDeEdadUseCase obtenerMayoresDeEdadUseCase;
    @Mock
    private ObtenerClientePorDniUseCase obtenerClientePorDniUseCase;
    @Mock
    private ObtenerClientesConTotalSuperiorUseCase obtenerClientesConTotalSuperiorUseCase;

    private ClienteController clienteController;

    @BeforeEach
    void setUp() {
        openMocks(this);
        clienteController = new ClienteController(
                obtenerClientesUseCase,
                obtenerMayoresDeEdadUseCase,
                obtenerClientePorDniUseCase,
                obtenerClientesConTotalSuperiorUseCase
        );
    }

    @Test
    void obtenerClientesSuccess() {
        ClienteDTO clienteDTO = ClienteDTO.builder()
                .dni(new Dni("11111111A"))
                .nombre("Juan")
                .build();
        when(obtenerClientesUseCase.ejecutar()).thenReturn(List.of(clienteDTO));

        ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientes();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void obtenerClientesEmptyList() {
        when(obtenerClientesUseCase.ejecutar()).thenReturn(List.of());

        try(MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            mockedMapper.when(() -> ClienteResponseMapper.toResponseList(anyList())).thenReturn(List.of());

            ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientes();

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertTrue(response.getBody().isEmpty());

            verify(obtenerClientesUseCase, times(1)).ejecutar();
        }
    }


    @Test
    void obtenerClientes_ExceptionThrown() {
        when(obtenerClientesUseCase.ejecutar()).thenThrow(new RuntimeException("Error en repositorio"));

        ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientes();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientesUseCase, times(1)).ejecutar();
    }

    @Test
    void obtenerClientePorDniSuccess() {
        String dni = "11111111A";
        ClienteDTO clienteDTO = ClienteDTO.builder()
                .dni(new Dni(dni))
                .nombre("Juan")
                .build();

        when(obtenerClientePorDniUseCase.ejecutar(dni)).thenReturn(Optional.of(clienteDTO));

        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(dni, response.getBody().getDni());
    }

    @Test
    void obtenerClientePorDniNotFound() {
        String dni = "9999999Z";
        when(obtenerClientePorDniUseCase.ejecutar(dni)).thenReturn(Optional.empty());

        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void obtenerClientesMayoresDeEdadExceptionTest() {
        when(obtenerMayoresDeEdadUseCase.ejecutar()).thenThrow(new RuntimeException("Error de conexión"));

        ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesMayoresDeEdad();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerMayoresDeEdadUseCase, times(1)).ejecutar();
    }

    @Test
    void obtenerClietnesSuperanCantidadSuccess() {
        double cantidad = 1000.0;
        ClienteDTO clienteDTO = crearClienteDTOConCuentas("11111111A", 1500.0);

        when(obtenerClientesConTotalSuperiorUseCase.ejecutar(cantidad)).thenReturn(List.of(clienteDTO));

        try(MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            ClienteResponse clienteResponse = crearClienteResponse("11111111A");
            mockedMapper.when(() -> ClienteResponseMapper.toResponseList(anyList())).thenReturn(List.of(clienteResponse));

            ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesSuperanCantidad(cantidad);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(1, response.getBody().size());

            verify(obtenerClientesConTotalSuperiorUseCase, times(1)).ejecutar(cantidad);
        }
    }


    @Test
    void obtenerClientesSuperanCantidadNullTest() {
        ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesSuperanCantidad(null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientesConTotalSuperiorUseCase, never()).ejecutar(anyDouble());
    }

    @Test
    void obtenerClientesSuperanCantidadVacioTest() {
        double cantidad = 50000.0;
        when(obtenerClientesConTotalSuperiorUseCase.ejecutar(cantidad))
                .thenReturn(List.of());

        try (MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            mockedMapper.when(() -> ClienteResponseMapper.toResponseList(anyList()))
                    .thenReturn(List.of());

            ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesSuperanCantidad(cantidad);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertTrue(response.getBody().isEmpty());

            verify(obtenerClientesConTotalSuperiorUseCase, times(1)).ejecutar(cantidad);
        }
    }
    @Test
    void obtenerClientesSuperanCantidadExceptionTest() {
        double cantidad = 1000.0;
        when(obtenerClientesConTotalSuperiorUseCase.ejecutar(cantidad))
                .thenThrow(new RuntimeException("Error de cálculo"));

        ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesSuperanCantidad(cantidad);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientesConTotalSuperiorUseCase, times(1)).ejecutar(cantidad);
    }

    @Test
    void obtenerClientesSuperanCantidadCeroTest() {
        double cantidad = 0.0;
        ClienteDTO clienteDTO = crearClienteDTOConCuentas("11111111A", 500.0);

        when(obtenerClientesConTotalSuperiorUseCase.ejecutar(cantidad))
                .thenReturn(List.of(clienteDTO));

        try (MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            ClienteResponse clienteResponse = crearClienteResponse("11111111A");
            mockedMapper.when(() -> ClienteResponseMapper.toResponseList(anyList()))
                    .thenReturn(List.of(clienteResponse));

            ResponseEntity<List<ClienteResponse>> response = clienteController.obtenerClientesSuperanCantidad(cantidad);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(1, response.getBody().size());

            verify(obtenerClientesConTotalSuperiorUseCase, times(1)).ejecutar(cantidad);
        }
    }

    @Test
    void obtenerClientePorDNISuccessTest() {
        String dni = "11111111A";
        ClienteDTO clienteDTO = crearClienteDTO(dni, LocalDate.of(1990, 1, 1));

        when(obtenerClientePorDniUseCase.ejecutar(dni))
                .thenReturn(Optional.of(clienteDTO));

        try (MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            ClienteResponse clienteResponse = crearClienteResponse(dni);
            mockedMapper.when(() -> ClienteResponseMapper.toResponse(clienteDTO))
                    .thenReturn(clienteResponse);

            ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(dni, response.getBody().getDni());
            assertEquals("Juan", response.getBody().getNombre());

            verify(obtenerClientePorDniUseCase, times(1)).ejecutar(dni);
        }
    }

    @Test
    void obtenerClientePorDNINotFoundTest() {
        String dni = "99999999Z";
        when(obtenerClientePorDniUseCase.ejecutar(dni))
                .thenReturn(Optional.empty());

        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientePorDniUseCase, times(1)).ejecutar(dni);
    }

    @Test
    void obtenerClientePorDNINullTest() {
        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientePorDniUseCase, never()).ejecutar(anyString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void obtenerClientePorDniVacíoTest(String dni) {
        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientePorDniUseCase, never()).ejecutar(dni);
    }

    @Test
    void obtenerClientePorDNIIllegalArgumentExceptionTest() {
        String dni = "123";
        when(obtenerClientePorDniUseCase.ejecutar(dni))
                .thenThrow(new IllegalArgumentException("DNI inválido"));

        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientePorDniUseCase, times(1)).ejecutar(dni);
    }

    @Test
    void obtenerClientePorDNIInternalServerErrorTest() {
        String dni = "11111111A";
        when(obtenerClientePorDniUseCase.ejecutar(dni))
                .thenThrow(new RuntimeException("Error de base de datos"));

        ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(obtenerClientePorDniUseCase, times(1)).ejecutar(dni);
    }

    @Test
    void obtenerClientePorDNIConCuentas() {
        String dni = "11111111A";
        ClienteDTO clienteDTO = crearClienteDTOConCuentas(dni, 1000.0);

        when(obtenerClientePorDniUseCase.ejecutar(dni))
                .thenReturn(Optional.of(clienteDTO));

        try (MockedStatic<ClienteResponseMapper> mockedMapper = mockStatic(ClienteResponseMapper.class)) {
            ClienteResponse clienteResponse = crearClienteResponseConCuentas(dni);
            mockedMapper.when(() -> ClienteResponseMapper.toResponse(clienteDTO))
                    .thenReturn(clienteResponse);

            ResponseEntity<ClienteResponse> response = clienteController.obtenerClientePorDNI(dni);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertNotNull(response.getBody().getCuentas());
            assertEquals(1, response.getBody().getCuentas().size());

            verify(obtenerClientePorDniUseCase, times(1)).ejecutar(dni);
        }
    }

    private ClienteDTO crearClienteDTO(String dni,
                                       LocalDate fechaNacimiento) {
        return ClienteDTO.builder()
                .dni(new Dni(dni))
                .nombre("Juan")
                .apellido1("Pérez")
                .apellido2("López")
                .fechaNacimiento(fechaNacimiento)
                .cuentas(List.of())
                .build();
    }

    private ClienteDTO crearClienteDTOConCuentas(String dni, double totalCuenta) {
        CuentaDTO cuentaDTO = CuentaDTO.builder()
                .id(1L)
                .dniCliente(dni)
                .tipoCuenta("NORMAL")
                .total(totalCuenta)
                .build();

        return ClienteDTO.builder()
                .dni(new Dni(dni))
                .nombre("Juan")
                .apellido1("Pérez")
                .apellido2("López")
                .fechaNacimiento(LocalDate.of(1990, 1, 1))
                .cuentas(List.of(cuentaDTO))
                .build();
    }

    private ClienteResponse crearClienteResponse(String dni) {
        ClienteResponse response = new ClienteResponse();
        response.setDni(dni);
        response.setNombre("Juan");
        response.setApellido1("Pérez");
        response.setApellido2("López");
        response.setFechaNacimiento(LocalDate.of(1990, 1, 1));
        return response;
    }

    private ClienteResponse crearClienteResponseConCuentas(String dni) {
        ClienteResponse response = crearClienteResponse(dni);

        CuentaResponse cuentaResponse = new CuentaResponse();
        cuentaResponse.setId(1L);
        cuentaResponse.setDniCliente(dni);
        cuentaResponse.setTipoCuenta("NORMAL");
        cuentaResponse.setTotal(1000.0);

        response.setCuentas(List.of(cuentaResponse));
        return response;
    }

}
