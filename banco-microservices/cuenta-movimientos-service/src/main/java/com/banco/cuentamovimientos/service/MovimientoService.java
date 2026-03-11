package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.domain.entity.Movimiento;
import com.banco.cuentamovimientos.dto.MovimientoDTO;
import com.banco.cuentamovimientos.exception.SaldoNoDisponibleException;
import com.banco.cuentamovimientos.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Movimientos - F2, F3: Registro de movimientos y validación de saldo.
 */
@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CuentaService cuentaService;
    private final MovimientoMapper mapper;

    @Transactional(readOnly = true)
    public List<MovimientoDTO> findAll() {
        return movimientoRepository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MovimientoDTO findById(Long id) {
        Movimiento m = movimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento no encontrado: " + id));
        return mapper.toDTO(m);
    }

    @Transactional
    public MovimientoDTO registrar(String numeroCuenta, MovimientoDTO dto) {
        Cuenta cuenta = cuentaService.findEntityByNumeroCuenta(numeroCuenta);
        BigDecimal valor = dto.getValor();

        // F3: Validar saldo - retiros (valor negativo) no pueden exceder saldo disponible
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal saldoActual = cuenta.getSaldoDisponible();
            if (saldoActual.add(valor).compareTo(BigDecimal.ZERO) < 0) {
                throw new SaldoNoDisponibleException("Saldo no disponible");
            }
        }

        // F2: Actualizar saldo y registrar transacción
        BigDecimal nuevoSaldo = cuenta.getSaldoDisponible().add(valor);
        cuenta.setSaldoDisponible(nuevoSaldo);

        Movimiento movimiento = Movimiento.builder()
                .fecha(LocalDateTime.now())
                .tipoMovimiento(dto.getTipoMovimiento())
                .valor(valor)
                .saldo(nuevoSaldo)
                .cuenta(cuenta)
                .build();

        movimiento = movimientoRepository.save(movimiento);
        return mapper.toDTO(movimiento);
    }

    @Transactional
    public MovimientoDTO create(MovimientoDTO dto) {
        if (dto.getCuentaId() == null) {
            throw new IllegalArgumentException("Cuenta es requerida");
        }
        Cuenta cuenta = cuentaService.findEntityById(dto.getCuentaId());
        return registrar(cuenta.getNumeroCuenta(), dto);
    }
}
