package com.example.cuentas.mappers.dto;

import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.domain.CuentaBancaria;

public class CuentaDTOMapper {

    public static CuentaDTO toDto(CuentaBancaria cuenta) {
        if (cuenta == null) {
            return null;
        }

        return CuentaDTO.builder()
                .id(cuenta.getId())
                .dniCliente(cuenta.getDniCliente().getValor())
                .tipoCuenta(cuenta.getTipoCuenta().getValor())
                .total(cuenta.getTotalValor())
                .build();
    }

    public static CuentaBancaria toEntity(CuentaDTO cuentaDTO) {
        if (cuentaDTO == null) {
            return null;
        }

        return CuentaBancaria.crear(
                cuentaDTO.getDniCliente(),
                cuentaDTO.getTipoCuenta(),
                cuentaDTO.getTotal()
        );
    }
}