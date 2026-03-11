package com.banco.cuentamovimientos.messaging;

import com.banco.cuentamovimientos.service.ClienteCacheService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Consumidor de eventos de Cliente - Comunicación asíncrona.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ClienteEventConsumer {

    private final ClienteCacheService clienteCache;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = RabbitConfig.QUEUE_CLIENTE)
    public void receive(String message) {
        try {
            ClienteEvent event = objectMapper.readValue(message, ClienteEvent.class);
            clienteCache.onClienteEvent(event);
        } catch (Exception e) {
            log.error("Error processing cliente event", e);
        }
    }
}
