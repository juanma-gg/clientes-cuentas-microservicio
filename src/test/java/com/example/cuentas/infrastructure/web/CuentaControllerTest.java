package com.example.cuentas.infrastructure.web;

import com.example.cuentas.api.model.ActualizarTotalCuentaRequest;
import com.example.cuentas.api.model.CuentaRequest;
import com.example.cuentas.api.model.CuentaResponse;
import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.usecase.ActualizarTotalUseCase;
import com.example.cuentas.application.usecase.CrearCuentaUseCase;
import com.example.cuentas.mappers.response.CuentaResponseMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CuentaControllerTest {

    @Mock
    private CrearCuentaUseCase crearCuentaUseCase;

    @Mock
    private ActualizarTotalUseCase actualizarTotalUseCase;

    private CuentaController cuentaController;

    @BeforeEach
    void setUp() {
        cuentaController = new CuentaController(crearCuentaUseCase, actualizarTotalUseCase);
    }

    @Test
    void crearCuentaBancariaSuccessTest() {
        CuentaRequest request = createCuentaRequest("11111111A", "NORMAL", 1000.0);

        CuentaDTO cuentaDTO = createCuentaDTO(1L, "11111111A", "NORMAL", 1000.0);

        when(crearCuentaUseCase.ejecutar("11111111A", "NORMAL", 1000.0))
                .thenReturn(cuentaDTO);

        try (MockedStatic<CuentaResponseMapper> mockedMapper = mockStatic(CuentaResponseMapper.class)) {
            CuentaResponse expectedResponse = createCuentaResponse(1L, "11111111A", "NORMAL", 1000.0);

            mockedMapper.when(() -> CuentaResponseMapper.toResponse(cuentaDTO))
                    .thenReturn(expectedResponse);

            ResponseEntity<CuentaResponse> response = cuentaController.crearCuentaBancaria(request);

            assertEquals(HttpStatus.CREATED, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(1L, response.getBody().getId());
            assertEquals("11111111A", response.getBody().getDniCliente());

            verify(crearCuentaUseCase, times(1)).ejecutar("11111111A", "NORMAL", 1000.0);
        }
    }

    @Test
    void crearCuentaBancariaIllegalArgumentExceptionTest() {
        CuentaRequest request = createCuentaRequest("11111111A", "NORMAL", -100.0);

        when(crearCuentaUseCase.ejecutar(anyString(), anyString(), anyDouble()))
                .thenThrow(new IllegalArgumentException("Total no puede ser negativo"));

        ResponseEntity<CuentaResponse> response = cuentaController.crearCuentaBancaria(request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(crearCuentaUseCase, times(1)).ejecutar("11111111A", "NORMAL", -100.0);
    }

    @Test
    void crearCuentaBancariaExceptionTest() {
        CuentaRequest request = createCuentaRequest("11111111A", "NORMAL", 1000.0);

        when(crearCuentaUseCase.ejecutar(anyString(), anyString(), anyDouble()))
                .thenThrow(new RuntimeException("Error de base de datos"));

        ResponseEntity<CuentaResponse> response = cuentaController.crearCuentaBancaria(request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(crearCuentaUseCase, times(1)).ejecutar("11111111A", "NORMAL", 1000.0);
    }

    @Test
    void actualizarTotalCuentaSuccessTest() {
        Long idCuenta = 1L;
        Double nuevoTotal = 1500.0;

        ActualizarTotalCuentaRequest request = new ActualizarTotalCuentaRequest();
        request.setTotal(nuevoTotal);

        CuentaDTO cuentaDTO = createCuentaDTO(idCuenta, "11111111A", "NORMAL", nuevoTotal);

        when(actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotal))
                .thenReturn(Optional.of(cuentaDTO));

        try (MockedStatic<CuentaResponseMapper> mockedMapper = mockStatic(CuentaResponseMapper.class)) {
            CuentaResponse expectedResponse = createCuentaResponse(idCuenta, "11111111A", "NORMAL", nuevoTotal);

            mockedMapper.when(() -> CuentaResponseMapper.toResponse(cuentaDTO))
                    .thenReturn(expectedResponse);

            ResponseEntity<CuentaResponse> response = cuentaController.actualizarTotalCuenta(idCuenta, request);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(idCuenta, response.getBody().getId());
            assertEquals(nuevoTotal, response.getBody().getTotal());

            verify(actualizarTotalUseCase, times(1)).ejecutar(idCuenta, nuevoTotal);
        }
    }

    @Test
    void actualizarTotalCuentaNotFoundTest() {
        Long idCuenta = 999L;
        Double nuevoTotal = 1500.0;

        ActualizarTotalCuentaRequest request = new ActualizarTotalCuentaRequest();
        request.setTotal(nuevoTotal);

        when(actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotal))
                .thenReturn(Optional.empty());

        ResponseEntity<CuentaResponse> response = cuentaController.actualizarTotalCuenta(idCuenta, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());

        verify(actualizarTotalUseCase, times(1)).ejecutar(idCuenta, nuevoTotal);
    }

    @Test
    void actualizarTotalCuentaIllegalArgumentExceptionTest() {
        Long idCuenta = 1L;
        Double nuevoTotalNegativo = -500.0;

        ActualizarTotalCuentaRequest request = new ActualizarTotalCuentaRequest();
        request.setTotal(nuevoTotalNegativo);

        when(actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotalNegativo))
                .thenThrow(new IllegalArgumentException("Total no puede ser negativo"));

        ResponseEntity<CuentaResponse> response = cuentaController.actualizarTotalCuenta(idCuenta, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(actualizarTotalUseCase, times(1)).ejecutar(idCuenta, nuevoTotalNegativo);
    }

    @Test
    void actualizarTotalCuentaExceptionTest() {
        Long idCuenta = 1L;
        Double nuevoTotal = 1500.0;

        ActualizarTotalCuentaRequest request = new ActualizarTotalCuentaRequest();
        request.setTotal(nuevoTotal);

        when(actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotal))
                .thenThrow(new RuntimeException("Error de conexión"));

        ResponseEntity<CuentaResponse> response = cuentaController.actualizarTotalCuenta(idCuenta, request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(actualizarTotalUseCase, times(1)).ejecutar(idCuenta, nuevoTotal);
    }

    @Test
    void actualizarTotalCuentaCeroTest() {
        Long idCuenta = 1L;
        Double nuevoTotal = 0.0;

        ActualizarTotalCuentaRequest request = new ActualizarTotalCuentaRequest();
        request.setTotal(nuevoTotal);

        CuentaDTO cuentaDTO = createCuentaDTO(idCuenta, "11111111A", "NORMAL", nuevoTotal);

        when(actualizarTotalUseCase.ejecutar(idCuenta, nuevoTotal))
                .thenReturn(Optional.of(cuentaDTO));

        try (MockedStatic<CuentaResponseMapper> mockedMapper = mockStatic(CuentaResponseMapper.class)) {
            CuentaResponse expectedResponse = createCuentaResponse(idCuenta, "11111111A", "NORMAL", nuevoTotal);

            mockedMapper.when(() -> CuentaResponseMapper.toResponse(cuentaDTO))
                    .thenReturn(expectedResponse);

            ResponseEntity<CuentaResponse> response = cuentaController.actualizarTotalCuenta(idCuenta, request);

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(0.0, response.getBody().getTotal());

            verify(actualizarTotalUseCase, times(1)).ejecutar(idCuenta, nuevoTotal);
        }
    }

    private CuentaRequest createCuentaRequest(String dniCliente, String tipoCuenta, Double total) {
        CuentaRequest request = new CuentaRequest();
        request.setDniCliente(dniCliente);
        request.setTipoCuenta(CuentaRequest.TipoCuentaEnum.fromValue(tipoCuenta));
        request.setTotal(total);
        return request;
    }

    private CuentaDTO createCuentaDTO(Long id, String dniCliente, String tipoCuenta, Double total) {
        return CuentaDTO.builder()
                .id(id)
                .dniCliente(dniCliente)
                .tipoCuenta(tipoCuenta)
                .total(total)
                .build();
    }

    private CuentaResponse createCuentaResponse(Long id, String dniCliente, String tipoCuenta, Double total) {
        CuentaResponse response = new CuentaResponse();
        response.setId(id);
        response.setDniCliente(dniCliente);
        response.setTipoCuenta(tipoCuenta);
        response.setTotal(total);
        return response;
    }

}