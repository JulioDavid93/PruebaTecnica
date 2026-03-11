package com.banco.cuentamovimientos.controller;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.dto.MovimientoDTO;
import com.banco.cuentamovimientos.repository.CuentaRepository;
import com.banco.cuentamovimientos.repository.MovimientoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * F6: Prueba de integración - Movimientos.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MovimientoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private MovimientoRepository movimientoRepository;

    @MockBean
    private com.banco.cuentamovimientos.service.ClienteCacheService clienteCacheService;

    @BeforeEach
    void setUp() {
        movimientoRepository.deleteAll();
        cuentaRepository.deleteAll();
    }

    @Test
    void integration_registrarDeposito_actualizaSaldo() throws Exception {
        Cuenta cuenta = Cuenta.builder()
                .numeroCuenta("478758")
                .tipoCuenta("Ahorro")
                .saldoInicial(new BigDecimal("2000"))
                .saldoDisponible(new BigDecimal("2000"))
                .estado(true)
                .clienteId("CLI001")
                .build();
        cuentaRepository.save(cuenta);

        MovimientoDTO dto = MovimientoDTO.builder()
                .tipoMovimiento("Deposito")
                .valor(new BigDecimal("100"))
                .build();

        mockMvc.perform(post("/api/movimientos/cuenta/478758")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.valor").value(100))
                .andExpect(jsonPath("$.saldo").value(2100));
    }
}
