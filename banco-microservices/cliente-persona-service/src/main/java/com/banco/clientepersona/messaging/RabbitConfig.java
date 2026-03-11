package com.banco.clientepersona.messaging;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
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
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(new Jackson2JsonMessageConverter());
        return template;
    }
}
