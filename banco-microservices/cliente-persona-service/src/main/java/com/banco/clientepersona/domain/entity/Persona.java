package com.banco.clientepersona.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

/**
 * Entidad base Persona - Clase raíz con datos comunes.
 * Estrategia JOINED para herencia con Cliente.
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public abstract class Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 20)
    private String genero;

    @Column
    private Integer edad;

    @Column(unique = true, nullable = false, length = 20)
    private String identificacion;

    @Column(length = 255)
    private String direccion;

    @Column(length = 20)
    private String telefono;
}
