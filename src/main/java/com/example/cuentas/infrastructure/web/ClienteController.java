package com.example.cuentas.infrastructure.web;

import com.example.cuentas.api.ClientesApi;
import com.example.cuentas.api.model.ClienteResponse;
import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.usecase.ObtenerClientePorDniUseCase;
import com.example.cuentas.application.usecase.ObtenerClientesConTotalSuperiorUseCase;
import com.example.cuentas.application.usecase.ObtenerClientesUseCase;
import com.example.cuentas.application.usecase.ObtenerMayoresDeEdadUseCase;
import com.example.cuentas.mappers.response.ClienteResponseMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClienteController implements ClientesApi {

    private final ObtenerClientesUseCase obtenerClientesUseCase;
    private final ObtenerMayoresDeEdadUseCase obtenerMayoresDeEdadUseCase;
    private final ObtenerClientePorDniUseCase obtenerClientePorDniUseCase;
    private final ObtenerClientesConTotalSuperiorUseCase obtenerClientesConTotalSuperiorUseCase;

    public ClienteController(
            ObtenerClientesUseCase obtenerClientesUseCase,
            ObtenerMayoresDeEdadUseCase obtenerMayoresDeEdadUseCase,
            ObtenerClientePorDniUseCase obtenerClientePorDniUseCase,
            ObtenerClientesConTotalSuperiorUseCase obtenerClientesConTotalSuperiorUseCase
    ) {
        this.obtenerClientesUseCase = obtenerClientesUseCase;
        this.obtenerMayoresDeEdadUseCase = obtenerMayoresDeEdadUseCase;
        this.obtenerClientePorDniUseCase = obtenerClientePorDniUseCase;
        this.obtenerClientesConTotalSuperiorUseCase = obtenerClientesConTotalSuperiorUseCase;
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> obtenerClientes() {
        try {
            List<ClienteDTO> clienteDTOs = obtenerClientesUseCase.ejecutar();

            List<ClienteResponse> response = ClienteResponseMapper.toResponseList(clienteDTOs);

            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> obtenerClientesMayoresDeEdad() {
        try {
            List<ClienteDTO> clienteDTOs = obtenerMayoresDeEdadUseCase.ejecutar();

            List<ClienteResponse> response = ClienteResponseMapper.toResponseList(clienteDTOs);

            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> obtenerClientesSuperanCantidad(Double cantidad) {
        try {
            if (cantidad == null) {
                return ResponseEntity.badRequest().build();
            }

            List<ClienteDTO> clienteDTOs = obtenerClientesConTotalSuperiorUseCase.ejecutar(cantidad);

            List<ClienteResponse> response = ClienteResponseMapper.toResponseList(clienteDTOs);

            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<ClienteResponse> obtenerClientePorDNI(String dni) {
        try {
            if (dni == null || dni.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            return obtenerClientePorDniUseCase.ejecutar(dni)
                    .map(clienteDTO -> {
                        ClienteResponse response = ClienteResponseMapper.toResponse(clienteDTO);
                        return ResponseEntity.ok(response);
                    })
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException exception) {
            // Si el dni no es válido
            return ResponseEntity.badRequest().build();
        } catch (Exception exception) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
