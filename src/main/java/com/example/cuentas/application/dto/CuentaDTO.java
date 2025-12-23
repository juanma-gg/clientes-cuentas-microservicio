package com.example.cuentas.application.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuentaDTO {
    private Long id;
    private String dniCliente;
    private String tipoCuenta;
    private double total;
}
