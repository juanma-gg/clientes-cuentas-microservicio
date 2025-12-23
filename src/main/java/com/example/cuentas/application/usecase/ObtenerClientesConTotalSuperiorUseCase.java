package com.example.cuentas.application.usecase;

import com.example.cuentas.application.dto.ClienteDTO;
import com.example.cuentas.application.port.ClienteRepositoryPort;
import com.example.cuentas.application.port.CuentaRepositoryPort;
import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.CuentaBancaria;
import com.example.cuentas.mappers.dto.ClienteDTOMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ObtenerClientesConTotalSuperiorUseCase {
    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    public ObtenerClientesConTotalSuperiorUseCase(
            ClienteRepositoryPort clienteRepository, CuentaRepositoryPort cuentaRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
    }

    public List<ClienteDTO> ejecutar(double cantidad) {
        List<Cliente> clientes = clienteRepository.findClientes();
        List<ClienteDTO> resultado = new ArrayList<>();

        for (Cliente cliente : clientes) {
            List<CuentaBancaria> cuentas = cuentaRepository.findByDniCliente(cliente.getDni().getValor());

            double totalCuenta = cuentas.stream().mapToDouble(CuentaBancaria::getTotalValor).sum();

            if (totalCuenta > cantidad) {
                ClienteDTO clienteDTO = ClienteDTOMapper.toDto(cliente, cuentas);
                resultado.add(clienteDTO);
            }
        }

        return resultado;
    }
}
