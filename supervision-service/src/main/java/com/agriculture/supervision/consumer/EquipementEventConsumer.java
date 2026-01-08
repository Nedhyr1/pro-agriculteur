package com.agriculture.supervision.consumer;

import com.agriculture.supervision.dto.EquipementEventDTO;
import com.agriculture.supervision.services.SupervisionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EquipementEventConsumer {
    
    private static final Logger logger = LoggerFactory.getLogger(EquipementEventConsumer.class);
    private final SupervisionService supervisionService;
    
    public EquipementEventConsumer(SupervisionService supervisionService) {
        this.supervisionService = supervisionService;
    }
    
    @RabbitListener(queues = "supervision.queue")
    public void handleEquipementEvent(EquipementEventDTO event) {
        try {
            logger.info("📨 Message reçu de RabbitMQ: {} #{} - {}", 
                event.getTypeEquipement(), 
                event.getEquipementId(),
                event.getTypeEvent());
            
            // Traiter l'événement
            supervisionService.processEvent(event);
            
            logger.info("✅ Événement traité avec succès");
            
        } catch (Exception e) {
            logger.error("❌ Erreur lors du traitement de l'événement: {}", e.getMessage(), e);
        }
    }
}