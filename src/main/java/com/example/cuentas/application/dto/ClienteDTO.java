package com.example.cuentas.application.dto;

import com.example.cuentas.domain.VO.Dni;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ClienteDTO {
    private Dni dni;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private LocalDate fechaNacimiento;
    private List<CuentaDTO> cuentas;
    private double totalCuentas;
}

