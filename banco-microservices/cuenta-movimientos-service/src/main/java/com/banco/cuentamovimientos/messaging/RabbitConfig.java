package com.banco.cuentamovimientos.messaging;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_CLIENTE = "banco.cliente.exchange";
    public static final String QUEUE_CLIENTE = "banco.cliente.queue";

    @Bean
    public DirectExchange clienteExchange() {
        return new DirectExchange(EXCHANGE_CLIENTE, true, false);
    }

    @Bean
    public Queue clienteQueue() {
        return new Queue(QUEUE_CLIENTE, true);
    }

    @Bean
    public Binding clienteBinding(Queue clienteQueue, DirectExchange clienteExchange) {
        return BindingBuilder.bind(clienteQueue).to(clienteExchange).with("cliente.event");
    }
}
