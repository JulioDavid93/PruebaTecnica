package com.banco.clientepersona.service;

import com.banco.clientepersona.domain.entity.Cliente;
import com.banco.clientepersona.messaging.ClienteEventPublisher;
import com.banco.clientepersona.repository.ClienteRepository;
import com.banco.clientepersona.dto.ClienteDTO;
import com.banco.clientepersona.exception.ClienteNotFoundException;
import com.banco.clientepersona.exception.DuplicateClienteException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de dominio para Cliente - Lógica de negocio.
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteEventPublisher eventPublisher;
    private final ClienteMapper mapper;

    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado con id: " + id));
        return mapper.toDTO(cliente);
    }

    @Transactional(readOnly = true)
    public ClienteDTO findByClienteId(String clienteId) {
        Cliente cliente = clienteRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado con clienteId: " + clienteId));
        return mapper.toDTO(cliente);
    }

    @Transactional
    public ClienteDTO create(ClienteDTO dto) {
        if (clienteRepository.existsByClienteId(dto.getClienteId())) {
            throw new DuplicateClienteException("Ya existe un cliente con clienteId: " + dto.getClienteId());
        }
        if (clienteRepository.existsByIdentificacion(dto.getIdentificacion())) {
            throw new DuplicateClienteException("Ya existe un cliente con identificación: " + dto.getIdentificacion());
        }
        Cliente cliente = mapper.toEntity(dto);
        cliente = clienteRepository.save(cliente);
        eventPublisher.publishClienteCreated(cliente);
        return mapper.toDTO(cliente);
    }

    @Transactional
    public ClienteDTO update(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado con id: " + id));
        mapper.updateEntity(cliente, dto);
        cliente = clienteRepository.save(cliente);
        eventPublisher.publishClienteUpdated(cliente);
        return mapper.toDTO(cliente);
    }

    @Transactional
    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ClienteNotFoundException("Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }
}
