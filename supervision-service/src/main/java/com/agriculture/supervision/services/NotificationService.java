package com.agriculture.supervision.services;

import com.agriculture.supervision.entities.SupervisionLog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
    
    public void sendNotification(SupervisionLog log) {
        String notification = String.format(
            "🔔 NOTIFICATION [%s] | %s #%d | %s | Exploitation: %d",
            log.getSeverite(),
            log.getTypeEquipement(),
            log.getEquipementId(),
            log.getMessage(),
            log.getExploitationId()
        );
        
        logger.warn(notification);
    }
}