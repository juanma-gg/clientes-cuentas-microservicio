package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.CuentaDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.mappers.dto.CuentaDTOMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CrearCuentaUseCase {

    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    private static final String NOMBRE_POR_DEFECTO = "NOMBRE POR DEFECTO";
    private static final String APELLIDO_POR_DEFECTO = "APELLIDO POR DEFECTO";
    private static final int EDAD_POR_DEFECTO = 18;

    public CrearCuentaUseCase(ClienteRepositoryPort clienteRepository, CuentaRepositoryPort cuentaRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
    }

    public CuentaDTO ejecutar(String dniCliente, String tipoCuenta, double totalInicial) {
        Cliente cliente = clienteRepository.findByDni(new Dni(dniCliente))
                .orElseGet(() -> {
                    Cliente nuevoCliente = new Cliente(
                            dniCliente,
                            NOMBRE_POR_DEFECTO,
                            APELLIDO_POR_DEFECTO,
                            APELLIDO_POR_DEFECTO,
                            LocalDate.now().minusYears(EDAD_POR_DEFECTO)
                    );
                    return clienteRepository.insertCliente(nuevoCliente);
                });

        CuentaBancaria cuenta = CuentaBancaria.crear(dniCliente, tipoCuenta, totalInicial);
        CuentaBancaria cuentaGuardada = cuentaRepository.insertCuenta(cuenta);

        return CuentaDTOMapper.toDto(cuentaGuardada);
    }
}
