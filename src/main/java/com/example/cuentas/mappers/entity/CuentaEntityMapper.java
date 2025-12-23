package com.example.cuentas.mappers.entity;

import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.domain.VO.TipoCuenta;
import com.example.cuentas.domain.VO.Total;
import com.example.cuentas.infrastructure.persistence.entity.CuentaJpaEntity;

public class CuentaEntityMapper {

    public static CuentaJpaEntity toEntity(CuentaBancaria cuenta) {
        if (cuenta == null) return null;

        CuentaJpaEntity entity = new CuentaJpaEntity();
        entity.setId(cuenta.getId());
        entity.setDniCliente(cuenta.getDniCliente().getValor());
        entity.setTipoCuenta(cuenta.getTipoCuenta().name());
        entity.setTotal(cuenta.getTotalValor());

        return entity;
    }

    public static CuentaBancaria toDomain(CuentaJpaEntity entity) {
        if (entity == null) return null;

        return CuentaBancaria.builder()
                .id(entity.getId())
                .dniCliente(new Dni(entity.getDniCliente()))
                .tipoCuenta(TipoCuenta.fromString(entity.getTipoCuenta()))
                .total(Total.crearInicial(entity.getTotal()))
                .build();
    }
}
