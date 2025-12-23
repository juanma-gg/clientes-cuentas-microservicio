package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.mappers.dto.ClienteDTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ObtenerClientePorDniUseCase {

    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    public ObtenerClientePorDniUseCase(ClienteRepositoryPort clienteRepository, CuentaRepositoryPort cuentaRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
    }

    public Optional<ClienteDTO> ejecutar(String dniStr) {
        Dni dni = new Dni(dniStr);
        Optional<Cliente> clienteOpt = clienteRepository.findByDni(dni);

        if (clienteOpt.isEmpty()) {
            return Optional.empty();
        }

        Cliente cliente = clienteOpt.get();

        List<CuentaBancaria> cuentas = cuentaRepository.findByDniCliente(cliente.getDni().getValor());
        ClienteDTO clienteDTO = ClienteDTOMapper.toDto(cliente, cuentas);

        return Optional.ofNullable(clienteDTO);
    }
}
