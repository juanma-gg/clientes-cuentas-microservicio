package com.example.cuentas.infrastructure.web;

import com.example.cuentas.api.CuentasApi;

import com.example.cuentas.api.model.ActualizarTotalCuentaRequest;
import com.example.cuentas.api.model.CuentaRequest;
import com.example.cuentas.api.model.CuentaResponse;
import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.usecase.ActualizarTotalUseCase;
import com.example.cuentas.application.usecase.CrearCuentaUseCase;
import com.example.cuentas.mappers.response.CuentaResponseMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CuentaController implements CuentasApi {
    private final CrearCuentaUseCase crearCuentaUseCase;
    private final ActualizarTotalUseCase actualizarTotalUseCase;

    public CuentaController(CrearCuentaUseCase crearCuentaUseCase, ActualizarTotalUseCase actualizarTotalUseCase) {
        this.crearCuentaUseCase = crearCuentaUseCase;
        this.actualizarTotalUseCase = actualizarTotalUseCase;
    }


    @Override
    public ResponseEntity<CuentaResponse> actualizarTotalCuenta(Long idCuenta, ActualizarTotalCuentaRequest actualizarTotalCuentaRequest) {
        try {
            return actualizarTotalUseCase.ejecutar(idCuenta, actualizarTotalCuentaRequest.getTotal())
                    .map(cuentaDTO -> {
                        CuentaResponse response = CuentaResponseMapper.toResponse(cuentaDTO);
                        return ResponseEntity.ok(response);
                    })
                    .orElseGet(() -> {
                        return ResponseEntity.notFound().build();
                    });
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().build();
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<CuentaResponse> crearCuentaBancaria(CuentaRequest cuentaRequest) {
        try {
            CuentaDTO cuentaDTO = crearCuentaUseCase.ejecutar(
                    cuentaRequest.getDniCliente(),
                    cuentaRequest.getTipoCuenta().getValue(),
                    cuentaRequest.getTotal()
            );

            CuentaResponse response = CuentaResponseMapper.toResponse(cuentaDTO);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().build();
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
