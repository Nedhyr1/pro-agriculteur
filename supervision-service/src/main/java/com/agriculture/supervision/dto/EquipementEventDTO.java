package com.agriculture.supervision.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipementEventDTO implements Serializable {
    private Long equipementId;
    private String typeEquipement; // POMPE ou CAPTEUR
    private String typeEvent; // CREATION, ETAT_CHANGE, BATTERIE_LOW
    private String ancienEtat;
    private String nouvelEtat;
    private Double batterieNiveau;
    private LocalDateTime timestamp;
    private Long exploitationId;
}