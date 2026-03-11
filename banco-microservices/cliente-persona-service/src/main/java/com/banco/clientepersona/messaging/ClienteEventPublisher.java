package com.banco.clientepersona.messaging;

import com.banco.clientepersona.domain.entity.Cliente;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Publicador de eventos de Cliente para comunicación asíncrona.
 * Permite a cuenta-movimientos-service mantener referencia de clientes.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ClienteEventPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public void publishClienteCreated(Cliente cliente) {
        ClienteEvent event = toEvent(cliente, "CREATED");
        publish(event);
    }

    public void publishClienteUpdated(Cliente cliente) {
        ClienteEvent event = toEvent(cliente, "UPDATED");
        publish(event);
    }

    private ClienteEvent toEvent(Cliente c, String action) {
        return ClienteEvent.builder()
                .id(c.getId())
                .clienteId(c.getClienteId())
                .nombre(c.getNombre())
                .identificacion(c.getIdentificacion())
                .estado(c.getEstado())
                .action(action)
                .build();
    }

    private void publish(ClienteEvent event) {
        try {
            String json = objectMapper.writeValueAsString(event);
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_CLIENTE, "cliente.event", json);
            log.debug("Event published: {}", event.getAction());
        } catch (JsonProcessingException e) {
            log.error("Error publishing cliente event", e);
        }
    }
}
