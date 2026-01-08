package com.agriculture.supervision.services;

import com.agriculture.supervision.dto.EquipementEventDTO;
import com.agriculture.supervision.entities.SupervisionLog;
import com.agriculture.supervision.repositories.SupervisionLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SupervisionService {
    
    private static final Logger logger = LoggerFactory.getLogger(SupervisionService.class);
    private final SupervisionLogRepository supervisionLogRepository;
    private final NotificationService notificationService;
    private final AlertService alertService;
    
    public SupervisionService(SupervisionLogRepository supervisionLogRepository,
                             NotificationService notificationService,
                             AlertService alertService) {
        this.supervisionLogRepository = supervisionLogRepository;
        this.notificationService = notificationService;
        this.alertService = alertService;
    }
    
    public SupervisionLog processEvent(EquipementEventDTO event) {
        logger.info("📥 Traitement événement: {} {} - {}", 
            event.getTypeEquipement(), event.getEquipementId(), event.getTypeEvent());
        
        // Déterminer la sévérité
        String severite = determineSeverity(event);
        
        // Créer le message descriptif
        String message = generateEventMessage(event);
        
        // Créer et sauvegarder le log
        SupervisionLog log = new SupervisionLog();
        log.setEquipementId(event.getEquipementId());
        log.setTypeEquipement(event.getTypeEquipement());
        log.setTypeEvent(event.getTypeEvent());
        log.setAncienEtat(event.getAncienEtat());
        log.setNouvelEtat(event.getNouvelEtat());
        log.setBatterieNiveau(event.getBatterieNiveau());
        log.setExploitationId(event.getExploitationId());
        log.setSeverite(severite);
        log.setMessage(message);
        log.setTimestamp(event.getTimestamp() != null ? event.getTimestamp() : LocalDateTime.now());
        log.setTraite(false);
        
        SupervisionLog savedLog = supervisionLogRepository.save(log);
        
        logger.info("📝 Log enregistré: ID={}, Sévérité={}", savedLog.getId(), severite);
        
        // Gérer les notifications et alertes
        handleNotifications(savedLog);
        handleAlerts(savedLog);
        
        return savedLog;
    }
    
    private String determineSeverity(EquipementEventDTO event) {
        switch (event.getTypeEvent()) {
            case "BATTERIE_LOW":
                return event.getBatterieNiveau() < 10.0 ? "CRITICAL" : "WARNING";
            case "ETAT_CHANGE":
                if ("EN_PANNE".equals(event.getNouvelEtat())) {
                    return "CRITICAL";
                } else if ("EN_MAINTENANCE".equals(event.getNouvelEtat())) {
                    return "WARNING";
                }
                return "INFO";
            case "CREATION":
                return "INFO";
            default:
                return "INFO";
        }
    }
    
    private String generateEventMessage(EquipementEventDTO event) {
        StringBuilder sb = new StringBuilder();
        
        switch (event.getTypeEvent()) {
            case "CREATION":
                sb.append("Création ").append(event.getTypeEquipement().toLowerCase())
                  .append(" ID: ").append(event.getEquipementId());
                break;
            case "ETAT_CHANGE":
                sb.append("Changement état: ")
                  .append(event.getAncienEtat()).append(" → ").append(event.getNouvelEtat());
                break;
            case "BATTERIE_LOW":
                sb.append("Batterie faible: ").append(event.getBatterieNiveau()).append("%");
                break;
            default:
                sb.append("Événement: ").append(event.getTypeEvent());
        }
        
        sb.append(" | Exploitation: ").append(event.getExploitationId());
        return sb.toString();
    }
    
    private void handleNotifications(SupervisionLog log) {
        if ("CRITICAL".equals(log.getSeverite()) || "WARNING".equals(log.getSeverite())) {
            notificationService.sendNotification(log);
        }
    }
    
    private void handleAlerts(SupervisionLog log) {
        if ("CRITICAL".equals(log.getSeverite())) {
            alertService.createAlert(log);
        }
    }
    
    public SupervisionLog markAsProcessed(Long logId) {
        SupervisionLog log = supervisionLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log non trouvé"));
        
        log.setTraite(true);
        log.setDateTraitement(LocalDateTime.now());
        
        return supervisionLogRepository.save(log);
    }
    
    public List<SupervisionLog> getLogsByExploitation(Long exploitationId) {
        return supervisionLogRepository.findByExploitationId(exploitationId);
    }
    
    public List<SupervisionLog> getCriticalLogs() {
        return supervisionLogRepository.findBySeverite("CRITICAL");
    }
    
    public List<SupervisionLog> getUnprocessedLogs() {
        return supervisionLogRepository.findByTraite(false);
    }
    
    public Long getStatistics(String eventType, int hours) {
        LocalDateTime since = LocalDateTime.now().minusHours(hours);
        return supervisionLogRepository.countByEventTypeSince(eventType, since);
    }
    
    public List<SupervisionLog> getAllLogs() {
        return supervisionLogRepository.findAll();
    }
}