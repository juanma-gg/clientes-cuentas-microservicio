package com.example.cuentas.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cuenta_bancaria")
@Getter
@Setter
public class CuentaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dni_cliente")
    private String dniCliente;

    @Column(name = "tipo_cuenta")
    private String tipoCuenta;

    @Column(name = "total")
    private double total;
}
