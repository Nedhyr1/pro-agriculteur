package com.agriculture.equipement.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.agriculture.equipement.config.RabbitMQConfig;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.UUID;

@Component
public class EquipementEventPublisher {
    
    private static final Logger logger = LoggerFactory.getLogger(EquipementEventPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    
    public EquipementEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    
    @Transactional
    @Retryable(
        value = {Exception.class},
        maxAttempts = 3,
        backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public void publishEvent(EquipementEvent event) {
        try {
            // Ajouter un timestamp si non présent
            if (event.getTimestamp() == null) {
                event.setTimestamp(LocalDateTime.now());
            }
            
            // Ajouter un ID de corrélation
            String correlationId = UUID.randomUUID().toString();
            
            logger.info("📤 Publication d'événement: {} {} - {}", 
                event.getTypeEquipement(), 
                event.getEquipementId(),
                event.getTypeEvent());
            
            // Convertir LocalDateTime en Date pour RabbitMQ
            Date timestamp = Date.from(event.getTimestamp()
                .atZone(ZoneId.systemDefault())
                .toInstant());
            
            rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                event,
                message -> {
                    message.getMessageProperties().setCorrelationId(correlationId);
                    message.getMessageProperties().setTimestamp(timestamp);
                    message.getMessageProperties().setContentType("application/json");
                    return message;
                }
            );
            
            logger.debug("✅ Événement publié - ID: {}", correlationId);
            
        } catch (Exception e) {
            logger.error("❌ Erreur lors de la publication d'événement: {}", event, e);
            throw e; // Pour que @Retryable fonctionne
        }
    }
}
