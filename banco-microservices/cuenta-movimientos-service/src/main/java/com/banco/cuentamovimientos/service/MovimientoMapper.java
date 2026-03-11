package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Movimiento;
import com.banco.cuentamovimientos.dto.MovimientoDTO;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {

    public MovimientoDTO toDTO(Movimiento entity) {
        if (entity == null) return null;
        return MovimientoDTO.builder()
                .id(entity.getId())
                .fecha(entity.getFecha())
                .tipoMovimiento(entity.getTipoMovimiento())
                .valor(entity.getValor())
                .saldo(entity.getSaldo())
                .cuentaId(entity.getCuenta().getId())
                .build();
    }
}
