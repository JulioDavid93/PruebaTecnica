package com.banco.clientepersona.messaging;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteEvent {
    private Long id;
    private String clienteId;
    private String nombre;
    private String identificacion;
    private Boolean estado;
    private String action;
}
