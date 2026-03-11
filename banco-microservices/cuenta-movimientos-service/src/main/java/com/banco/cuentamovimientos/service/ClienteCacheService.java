package com.banco.cuentamovimientos.service;

import com.banco.cuentamovimientos.messaging.ClienteEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Cache local de clientes - Sincronizado vía eventos RabbitMQ.
 * Resiliencia: si no hay datos en cache, retorna el clienteId.
 */
@Service
@Slf4j
public class ClienteCacheService {

    private final Map<String, String> clienteNombres = new ConcurrentHashMap<>();

    public void onClienteEvent(ClienteEvent event) {
        clienteNombres.put(event.getClienteId(), event.getNombre());
        log.debug("Cliente cache updated: {} -> {}", event.getClienteId(), event.getNombre());
    }

    public String getNombreCliente(String clienteId) {
        return clienteNombres.getOrDefault(clienteId, clienteId);
    }
}
