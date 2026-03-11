package com.banco.cuentamovimientos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoDTO {

    private Long id;
    private LocalDateTime fecha;

    @NotNull(message = "Tipo de movimiento es requerido")
    private String tipoMovimiento;

    @NotNull(message = "Valor es requerido")
    private BigDecimal valor;

    private BigDecimal saldo;
    private Long cuentaId;
}
