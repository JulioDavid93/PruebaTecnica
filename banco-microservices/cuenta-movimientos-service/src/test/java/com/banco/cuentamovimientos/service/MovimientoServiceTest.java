package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.dto.MovimientoDTO;
import com.banco.cuentamovimientos.exception.SaldoNoDisponibleException;
import com.banco.cuentamovimientos.repository.MovimientoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimientoServiceTest {

    @Mock
    private MovimientoRepository movimientoRepository;

    @Mock
    private CuentaService cuentaService;

    @Mock
    private MovimientoMapper movimientoMapper;

    private MovimientoService movimientoService;

    @BeforeEach
    void setUp() {
        movimientoService = new MovimientoService(movimientoRepository, cuentaService, movimientoMapper);
    }

    @Test
    void registrar_retiroConSaldoSuficiente_debeActualizarSaldo() {
        Cuenta cuenta = Cuenta.builder()
                .id(1L)
                .numeroCuenta("478758")
                .saldoDisponible(new BigDecimal("2000"))
                .clienteId("CLI001")
                .build();
        when(cuentaService.findEntityByNumeroCuenta("478758")).thenReturn(cuenta);

        MovimientoDTO dto = MovimientoDTO.builder()
                .tipoMovimiento("Retiro")
                .valor(new BigDecimal("-575"))
                .build();

        assertDoesNotThrow(() -> movimientoService.registrar("478758", dto));
    }

    @Test
    void registrar_retiroSinSaldo_debeLanzarSaldoNoDisponible() {
        Cuenta cuenta = Cuenta.builder()
                .id(1L)
                .numeroCuenta("495878")
                .saldoDisponible(BigDecimal.ZERO)
                .clienteId("CLI002")
                .build();
        when(cuentaService.findEntityByNumeroCuenta("495878")).thenReturn(cuenta);

        MovimientoDTO dto = MovimientoDTO.builder()
                .tipoMovimiento("Retiro")
                .valor(new BigDecimal("-100"))
                .build();

        assertThrows(SaldoNoDisponibleException.class, () ->
                movimientoService.registrar("495878", dto));
    }
}
