package com.banco.clientepersona.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDTO {

    private Long id;

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    private String genero;
    private Integer edad;

    @NotBlank(message = "La identificación es requerida")
    private String identificacion;

    private String direccion;
    private String telefono;

    @NotBlank(message = "El clienteId es requerido")
    private String clienteId;

    private String contrasena;

    @NotNull(message = "El estado es requerido")
    private Boolean estado;
}
