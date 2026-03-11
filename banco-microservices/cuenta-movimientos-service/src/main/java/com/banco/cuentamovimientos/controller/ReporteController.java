package com.banco.cuentamovimientos.controller;

import com.banco.cuentamovimientos.dto.ReporteEstadoCuentaDTO;
import com.banco.cuentamovimientos.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * F4: Reportes - Estado de cuenta por rango de fechas y cliente.
 * GET /api/reportes?clienteId=X&fechaInicio=2022-01-01&fechaFin=2022-12-31
 */
@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReporteController {

    private final ReporteService reporteService;

    @GetMapping
    public ResponseEntity<ReporteEstadoCuentaDTO> getEstadoCuenta(
            @RequestParam String clienteId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return ResponseEntity.ok(reporteService.generarEstadoCuenta(clienteId, fechaInicio, fechaFin));
    }
}
