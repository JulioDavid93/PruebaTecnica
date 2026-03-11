package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.dto.CuentaDTO;
import org.springframework.stereotype.Component;

@Component
public class CuentaMapper {

    public CuentaDTO toDTO(Cuenta entity) {
        if (entity == null) return null;
        return CuentaDTO.builder()
                .id(entity.getId())
                .numeroCuenta(entity.getNumeroCuenta())
                .tipoCuenta(entity.getTipoCuenta())
                .saldoInicial(entity.getSaldoInicial())
                .saldoDisponible(entity.getSaldoDisponible())
                .estado(entity.getEstado())
                .clienteId(entity.getClienteId())
                .build();
    }

    public Cuenta toEntity(CuentaDTO dto) {
        if (dto == null) return null;
        return Cuenta.builder()
                .numeroCuenta(dto.getNumeroCuenta())
                .tipoCuenta(dto.getTipoCuenta())
                .saldoInicial(dto.getSaldoInicial())
                .saldoDisponible(dto.getSaldoInicial())
                .estado(dto.getEstado() != null ? dto.getEstado() : true)
                .clienteId(dto.getClienteId())
                .build();
    }

    public void updateEntity(Cuenta entity, CuentaDTO dto) {
        if (dto.getTipoCuenta() != null) entity.setTipoCuenta(dto.getTipoCuenta());
        if (dto.getEstado() != null) entity.setEstado(dto.getEstado());
    }
}
