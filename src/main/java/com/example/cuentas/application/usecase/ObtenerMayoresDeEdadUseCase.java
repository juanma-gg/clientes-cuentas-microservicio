package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.mappers.dto.ClienteDTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObtenerMayoresDeEdadUseCase {
    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    public ObtenerMayoresDeEdadUseCase(ClienteRepositoryPort clienteRepository, CuentaRepositoryPort cuentaRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
    }

    public List<ClienteDTO> ejecutar() {
        List<Cliente> clientes = clienteRepository.findClientes().stream()
                .filter(Cliente::esMayorDeEdad)
                .toList();

        return clientes.stream()
                .map(cliente -> {
                    List<CuentaBancaria> cuentas = cuentaRepository.findByDniCliente(cliente.getDni().getValor());
                    return ClienteDTOMapper.toDto(cliente, cuentas);
                }).toList();
    }
}
