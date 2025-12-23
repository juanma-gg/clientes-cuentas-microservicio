package com.example.cuentas.application.port;

import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.infrastructure.persistence.repository.CuentaJpaRepository;
import com.example.cuentas.mappers.entity.CuentaEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CuentaRepositoryPort {

    private final CuentaJpaRepository cuentaRepository;

    public CuentaRepositoryPort(CuentaJpaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public List<CuentaBancaria> findByDniCliente(String dniCliente) {
        return cuentaRepository.findByDniCliente(dniCliente).stream()
                .map(CuentaEntityMapper::toDomain).toList();
    }

    public Optional<CuentaBancaria> findCuentaById(Long id) {
        return cuentaRepository.findById(id).map(CuentaEntityMapper::toDomain);
    }

    public CuentaBancaria insertCuenta(CuentaBancaria cuentaBancaria) {
        return CuentaEntityMapper.toDomain(
                cuentaRepository.save(CuentaEntityMapper.toEntity(cuentaBancaria))
        );
    }
}
