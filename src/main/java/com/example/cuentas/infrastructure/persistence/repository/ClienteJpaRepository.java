package com.example.cuentas.infrastructure.persistence.repository;

import com.example.cuentas.infrastructure.persistence.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, String> {
}
