package com.banco.clientepersona.domain.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad Cliente - Hereda de Persona.
 * Clave primaria: clienteId (única)
 */
@Entity
@Table(name = "clientes", uniqueConstraints = {
    @UniqueConstraint(columnNames = "cliente_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class Cliente extends Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cliente_id", unique = true, nullable = false, length = 50)
    @EqualsAndHashCode.Include
    private String clienteId;

    @Column(nullable = false, length = 255)
    private String contrasena;

    @Column(nullable = false)
    private Boolean estado;

    public Cliente(String nombre, String genero, Integer edad, String identificacion,
                   String direccion, String telefono, String clienteId, String contrasena, Boolean estado) {
        super(nombre, genero, edad, identificacion, direccion, telefono);
        this.clienteId = clienteId;
        this.contrasena = contrasena;
        this.estado = estado;
    }
}
