package com.example.cuentas.mappers.dto;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;

import java.util.List;

public class ClienteDTOMapper {
    public static ClienteDTO toDto(Cliente cliente, List<CuentaBancaria> cuentas) {
        if (cliente == null) {
            return null;
        }

        List<CuentaDTO> cuentaDTOs = cuentas.stream()
                .map(CuentaDTOMapper::toDto)
                .toList();

        return ClienteDTO.builder()
                .dni(cliente.getDni())
                .nombre(cliente.getNombre())
                .apellido1(cliente.getApellido1())
                .apellido2(cliente.getApellido2())
                .fechaNacimiento(cliente.getFechaNacimiento())
                .cuentas(cuentaDTOs)
                .build();
    }
}
