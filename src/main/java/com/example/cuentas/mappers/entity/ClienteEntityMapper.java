package com.example.cuentas.mappers.entity;

import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.infrastructure.persistence.entity.ClienteJpaEntity;

public class ClienteEntityMapper {
    public static Cliente toDomain(ClienteJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Cliente(
                new Dni(entity.getDni()),
                entity.getNombre(),
                entity.getApellido1(),
                entity.getApellido2(),
                entity.getFechaNacimiento()
        );
    }

    public static ClienteJpaEntity toEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        ClienteJpaEntity entity = new ClienteJpaEntity();
        entity.setDni(cliente.getDni().getValor());
        entity.setNombre(cliente.getNombre());
        entity.setApellido1(cliente.getApellido1());
        entity.setApellido2(cliente.getApellido2());
        entity.setFechaNacimiento(cliente.getFechaNacimiento());

        return entity;
    }
}
