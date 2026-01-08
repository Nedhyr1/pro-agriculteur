package com.agriculture.supervision.services;

import com.agriculture.supervision.entities.SupervisionLog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class AlertService {
    
    private static final Logger logger = LoggerFactory.getLogger(AlertService.class);
    private final Map<Long, LocalDateTime> lastCriticalAlertTime = new HashMap<>();
    private static final int ALERT_COOLDOWN_MINUTES = 30;
    
    public void createAlert(SupervisionLog log) {
        Long exploitationId = log.getExploitationId();
        LocalDateTime now = LocalDateTime.now();
        
        // Vérifier le cooldown pour éviter les alertes trop fréquentes
        if (lastCriticalAlertTime.containsKey(exploitationId)) {
            LocalDateTime lastAlert = lastCriticalAlertTime.get(exploitationId);
            if (lastAlert.plusMinutes(ALERT_COOLDOWN_MINUTES).isAfter(now)) {
                logger.info("⏳ Alerte en cooldown pour l'exploitation {}", exploitationId);
                return;
            }
        }
        
        // Créer l'alerte
        String alertMessage = String.format(
            "🚨 ALERTE CRITIQUE | %s #%d | %s | Exploitation: %d | Action requise!",
            log.getTypeEquipement(),
            log.getEquipementId(),
            log.getMessage(),
            log.getExploitationId()
        );
        
        logger.error(alertMessage);
        
        // Mettre à jour le timestamp de la dernière alerte
        lastCriticalAlertTime.put(exploitationId, now);
    }
}