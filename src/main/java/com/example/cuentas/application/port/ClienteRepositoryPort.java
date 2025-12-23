package com.example.cuentas.application.port;

import com.example.cuentas.domain.Cliente;
import com.example.cuentas.domain.VO.Dni;
import com.example.cuentas.infrastructure.persistence.repository.ClienteJpaRepository;
import com.example.cuentas.mappers.entity.ClienteEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ClienteRepositoryPort {
    private final ClienteJpaRepository clienteRepository;

    public ClienteRepositoryPort(ClienteJpaRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> findClientes() {
        return clienteRepository.findAll().stream().map(ClienteEntityMapper::toDomain).toList();
    }

    public Optional<Cliente> findByDni(Dni dni) {
        return clienteRepository.findById(dni.getValor()).map(ClienteEntityMapper::toDomain);
    }

    public Cliente insertCliente(Cliente cliente) {
        return ClienteEntityMapper.toDomain(
                clienteRepository.save(ClienteEntityMapper.toEntity(cliente))
        );
    }
}
