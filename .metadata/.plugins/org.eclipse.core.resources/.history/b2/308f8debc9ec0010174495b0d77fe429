package com.agriculture.equipement.config;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;

@Configuration
@EnableRetry
public class RabbitMQAdvancedConfig {
    
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jackson2JsonMessageConverter());
        
        // Activer les confirmations de publication
        rabbitTemplate.setMandatory(true);
        
        // Callback pour les retours de messages
        rabbitTemplate.setReturnsCallback(returned -> {
            System.err.println("❌ Message retourné - Échange: " + returned.getExchange() 
                + ", Routing Key: " + returned.getRoutingKey()
                + ", Code: " + returned.getReplyCode()
                + ", Texte: " + returned.getReplyText());
        });
        
        return rabbitTemplate;
    }
    
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
