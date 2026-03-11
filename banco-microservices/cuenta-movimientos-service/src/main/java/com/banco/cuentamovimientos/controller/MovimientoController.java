package com.banco.cuentamovimientos.controller;

import com.banco.cuentamovimientos.dto.MovimientoDTO;
import com.banco.cuentamovimientos.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MovimientoController {

    private final MovimientoService movimientoService;

    @GetMapping
    public ResponseEntity<List<MovimientoDTO>> getAll() {
        return ResponseEntity.ok(movimientoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovimientoDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(movimientoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<MovimientoDTO> create(@Valid @RequestBody MovimientoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.create(dto));
    }

    @PostMapping("/cuenta/{numeroCuenta}")
    public ResponseEntity<MovimientoDTO> registrar(@PathVariable String numeroCuenta, @Valid @RequestBody MovimientoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.registrar(numeroCuenta, dto));
    }
}
