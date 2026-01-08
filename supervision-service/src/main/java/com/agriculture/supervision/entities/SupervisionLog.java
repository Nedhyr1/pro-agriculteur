package com.agriculture.supervision.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "supervision_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupervisionLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "equipement_id", nullable = false)
    private Long equipementId;
    
    @Column(name = "type_equipement", nullable = false)
    private String typeEquipement; // POMPE, CAPTEUR
    
    @Column(name = "type_event", nullable = false)
    private String typeEvent; // CREATION, ETAT_CHANGE, BATTERIE_LOW
    
    @Column(name = "ancien_etat")
    private String ancienEtat;
    
    @Column(name = "nouvel_etat")
    private String nouvelEtat;
    
    @Column(name = "batterie_niveau")
    private Double batterieNiveau;
    
    @Column(name = "exploitation_id", nullable = false)
    private Long exploitationId;
    
    @Column(name = "severite")
    private String severite; // INFO, WARNING, ERROR, CRITICAL
    
    @Column(name = "message", length = 1000)
    private String message;
    
    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;
    
    @Column(name = "traite")
    private boolean traite = false;
    
    @Column(name = "date_traitement")
    private LocalDateTime dateTraitement;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}