package com.banco.cuentamovimientos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuentaDTO {

    private Long id;

    @NotBlank(message = "Número de cuenta es requerido")
    private String numeroCuenta;

    @NotBlank(message = "Tipo de cuenta es requerido")
    private String tipoCuenta;

    @NotNull(message = "Saldo inicial es requerido")
    private BigDecimal saldoInicial;

    @NotNull(message = "Estado es requerido")
    private Boolean estado;

    @NotBlank(message = "Cliente ID es requerido")
    private String clienteId;

    private BigDecimal saldoDisponible;
}
