package com.banco.clientepersona.service;

import com.banco.clientepersona.domain.entity.Cliente;
import com.banco.clientepersona.dto.ClienteDTO;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDTO toDTO(Cliente entity) {
        if (entity == null) return null;
        return ClienteDTO.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .genero(entity.getGenero())
                .edad(entity.getEdad())
                .identificacion(entity.getIdentificacion())
                .direccion(entity.getDireccion())
                .telefono(entity.getTelefono())
                .clienteId(entity.getClienteId())
                .contrasena(entity.getContrasena())
                .estado(entity.getEstado())
                .build();
    }

    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        return Cliente.builder()
                .nombre(dto.getNombre())
                .genero(dto.getGenero())
                .edad(dto.getEdad())
                .identificacion(dto.getIdentificacion())
                .direccion(dto.getDireccion())
                .telefono(dto.getTelefono())
                .clienteId(dto.getClienteId())
                .contrasena(dto.getContrasena() != null ? dto.getContrasena() : "default")
                .estado(dto.getEstado() != null ? dto.getEstado() : true)
                .build();
    }

    public void updateEntity(Cliente entity, ClienteDTO dto) {
        if (dto.getNombre() != null) entity.setNombre(dto.getNombre());
        if (dto.getGenero() != null) entity.setGenero(dto.getGenero());
        if (dto.getEdad() != null) entity.setEdad(dto.getEdad());
        if (dto.getIdentificacion() != null) entity.setIdentificacion(dto.getIdentificacion());
        if (dto.getDireccion() != null) entity.setDireccion(dto.getDireccion());
        if (dto.getTelefono() != null) entity.setTelefono(dto.getTelefono());
        if (dto.getContrasena() != null) entity.setContrasena(dto.getContrasena());
        if (dto.getEstado() != null) entity.setEstado(dto.getEstado());
    }
}
