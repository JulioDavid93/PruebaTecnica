package com.banco.cuentamovimientos.messaging;

import lombok.Data;

@Data
public class ClienteEvent {
    private Long id;
    private String clienteId;
    private String nombre;
    private String identificacion;
    private Boolean estado;
    private String action;
}
