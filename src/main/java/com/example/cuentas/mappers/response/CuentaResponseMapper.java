package com.example.cuentas.mappers.response;

import com.example.cuentas.api.model.CuentaResponse;
import com.example.cuentas.application.dto.CuentaDTO;

public class CuentaResponseMapper {

    public static CuentaResponse toResponse(CuentaDTO cuenta) {
        if (cuenta == null) {
            return null;
        }

        CuentaResponse response = new CuentaResponse();
        response.setId(cuenta.getId());
        response.setDniCliente(cuenta.getDniCliente());
        response.setTotal(cuenta.getTotal());
        response.setTipoCuenta(cuenta.getTipoCuenta());

        return response;
    }

}
