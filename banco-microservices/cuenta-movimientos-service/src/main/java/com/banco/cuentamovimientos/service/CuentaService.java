package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.domain.entity.Cuenta;
import com.banco.cuentamovimientos.dto.CuentaDTO;
import com.banco.cuentamovimientos.exception.CuentaNotFoundException;
import com.banco.cuentamovimientos.exception.DuplicateCuentaException;
import com.banco.cuentamovimientos.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuentaService {

    private final CuentaRepository cuentaRepository;
    private final CuentaMapper mapper;

    @Transactional(readOnly = true)
    public List<CuentaDTO> findAll() {
        return cuentaRepository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CuentaDTO findById(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada con id: " + id));
        return mapper.toDTO(cuenta);
    }

    @Transactional(readOnly = true)
    public Cuenta findEntityById(Long id) {
        return cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada con id: " + id));
    }

    @Transactional(readOnly = true)
    public Cuenta findEntityByNumeroCuenta(String numeroCuenta) {
        return cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));
    }

    @Transactional
    public CuentaDTO create(CuentaDTO dto) {
        if (cuentaRepository.existsByNumeroCuenta(dto.getNumeroCuenta())) {
            throw new DuplicateCuentaException("Ya existe cuenta con número: " + dto.getNumeroCuenta());
        }
        Cuenta cuenta = mapper.toEntity(dto);
        cuenta.setSaldoDisponible(dto.getSaldoInicial());
        cuenta = cuentaRepository.save(cuenta);
        return mapper.toDTO(cuenta);
    }

    @Transactional
    public CuentaDTO update(Long id, CuentaDTO dto) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada con id: " + id));
        mapper.updateEntity(cuenta, dto);
        cuenta = cuentaRepository.save(cuenta);
        return mapper.toDTO(cuenta);
    }

    @Transactional
    public void delete(Long id) {
        if (!cuentaRepository.existsById(id)) {
            throw new CuentaNotFoundException("Cuenta no encontrada con id: " + id);
        }
        cuentaRepository.deleteById(id);
    }
}
