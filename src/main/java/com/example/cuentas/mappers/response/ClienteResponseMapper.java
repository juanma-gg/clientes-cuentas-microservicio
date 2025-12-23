package com.example.cuentas.mappers.response;

import com.example.cuentas.api.model.ClienteResponse;
import com.example.cuentas.api.model.CuentaResponse;
import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.dto.CuentaDTO;

import java.util.List;

public class ClienteResponseMapper {
    public static ClienteResponse toResponse(ClienteDTO clienteDTO) {
        if (clienteDTO == null) {
            return null;
        }

        ClienteResponse response = new ClienteResponse();
        response.setDni(clienteDTO.getDni().getValor());
        response.setNombre(clienteDTO.getNombre());
        response.setApellido1(clienteDTO.getApellido1());
        response.setApellido2(clienteDTO.getApellido2());
        response.setFechaNacimiento(clienteDTO.getFechaNacimiento());

        if (clienteDTO.getCuentas() != null) {
            List<CuentaResponse> cuentasResponse = clienteDTO.getCuentas().stream()
                    .map(CuentaResponseMapper::toResponse)
                    .toList();
            response.setCuentas(cuentasResponse);

            double totalCuentas = clienteDTO.getCuentas().stream()
                    .mapToDouble(CuentaDTO::getTotal)
                    .sum();
            response.setTotalCuentas(totalCuentas);
        }
        return response;
    }

    public static List<ClienteResponse> toResponseList(List<ClienteDTO> clienteDTOs) {
        return clienteDTOs.stream()
                .map(ClienteResponseMapper::toResponse)
                .toList();
    }
}
