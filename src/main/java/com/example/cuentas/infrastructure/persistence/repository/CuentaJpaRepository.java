package com.example.cuentas.infrastructure.persistence.repository;

import com.example.cuentas.infrastructure.persistence.entity.CuentaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuentaJpaRepository extends JpaRepository<CuentaJpaEntity, Long> {
    @Query("""
            SELECT c
            FROM CuentaJpaEntity c
            WHERE c.dniCliente = :dniCliente
            """)
    List<CuentaJpaEntity> findByDniCliente(@Param("dniCliente") String dniCliente);
}
