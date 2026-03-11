package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.domain.entity.Movimiento;
import com.banco.cuentamovimientos.dto.ReporteEstadoCuentaDTO;
import com.banco.cuentamovimientos.repository.CuentaRepository;
import com.banco.cuentamovimientos.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * F4: Servicio de reportes - Estado de cuenta por rango de fechas y cliente.
 */
@Service
@RequiredArgsConstructor
public class ReporteService {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;
    private final ClienteCacheService clienteCache;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Transactional(readOnly = true)
    public ReporteEstadoCuentaDTO generarEstadoCuenta(String clienteId, LocalDate fechaInicio, LocalDate fechaFin) {
        LocalDateTime inicio = fechaInicio.atStartOfDay();
        LocalDateTime fin = fechaFin.atTime(23, 59, 59);

        List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);
        String nombreCliente = clienteCache.getNombreCliente(clienteId);

        List<ReporteEstadoCuentaDTO.CuentaReporteDTO> cuentasReporte = cuentas.stream()
                .map(c -> buildCuentaReporte(c, inicio, fin))
                .collect(Collectors.toList());

        return ReporteEstadoCuentaDTO.builder()
                .cliente(nombreCliente)
                .clienteId(clienteId)
                .fechaInicio(fechaInicio.format(DateTimeFormatter.ISO_LOCAL_DATE))
                .fechaFin(fechaFin.format(DateTimeFormatter.ISO_LOCAL_DATE))
                .cuentas(cuentasReporte)
                .build();
    }

    private ReporteEstadoCuentaDTO.CuentaReporteDTO buildCuentaReporte(Cuenta cuenta, LocalDateTime inicio, LocalDateTime fin) {
        List<Movimiento> movimientos = movimientoRepository.findByClienteAndFechaBetween(
                cuenta.getClienteId(), inicio, fin).stream()
                .filter(m -> m.getCuenta().getId().equals(cuenta.getId()))
                .collect(Collectors.toList());

        List<ReporteEstadoCuentaDTO.MovimientoReporteDTO> movs = movimientos.stream()
                .map(m -> ReporteEstadoCuentaDTO.MovimientoReporteDTO.builder()
                        .fecha(m.getFecha().format(FORMATTER))
                        .tipoMovimiento(m.getTipoMovimiento())
                        .valor(m.getValor())
                        .saldo(m.getSaldo())
                        .build())
                .collect(Collectors.toList());

        return ReporteEstadoCuentaDTO.CuentaReporteDTO.builder()
                .numeroCuenta(cuenta.getNumeroCuenta())
                .tipoCuenta(cuenta.getTipoCuenta())
                .saldoInicial(cuenta.getSaldoInicial())
                .saldoDisponible(cuenta.getSaldoDisponible())
                .estado(cuenta.getEstado())
                .movimientos(movs)
                .build();
    }
}
