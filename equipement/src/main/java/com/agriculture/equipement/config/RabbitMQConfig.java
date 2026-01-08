package com.agriculture.equipement.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class RabbitMQConfig {
    
    public static final String EXCHANGE_NAME = "equipement.exchange";
    public static final String QUEUE_SUPERVISION = "supervision.queue";
    public static final String ROUTING_KEY = "equipement.event";
    
    @Bean
    public TopicExchange equipementExchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false); // durable, non auto-delete
    }
    
    @Bean
    public Queue supervisionQueue() {
        Map<String, Object> arguments = new HashMap<>();
        arguments.put("x-max-length", 10000);
        arguments.put("x-message-ttl", 604800000);
        
        return new Queue(QUEUE_SUPERVISION, true, false, false, arguments);
    }
    
    @Bean
    public Binding binding() {
        return BindingBuilder.bind(supervisionQueue())
                .to(equipementExchange())
                .with(ROUTING_KEY);
    }
}