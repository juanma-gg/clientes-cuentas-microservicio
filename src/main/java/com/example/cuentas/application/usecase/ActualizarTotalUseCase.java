package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.mappers.dto.CuentaDTOMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ActualizarTotalUseCase {
    private final CuentaRepositoryPort cuentaRepository;

    public ActualizarTotalUseCase(CuentaRepositoryPort cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public Optional<CuentaDTO> ejecutar(Long idCuenta, double nuevoTotal) {
        if (idCuenta == null) {
            throw new IllegalArgumentException("El ID de la cuenta no puede ser nulo.");
        }

        return cuentaRepository.findCuentaById(idCuenta).map(cuentaBancaria -> {
            CuentaBancaria cuentaActualizada = cuentaBancaria.actualizarTotal(nuevoTotal);
            CuentaBancaria cuentaGuardada = cuentaRepository.insertCuenta(cuentaActualizada);
            return CuentaDTOMapper.toDto(cuentaGuardada);
        });
    }
}
