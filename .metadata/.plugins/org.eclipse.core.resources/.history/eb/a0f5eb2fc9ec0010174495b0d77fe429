package com.agriculture.equipement.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "pompes_connectees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PompeConnectee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "exploitation_id", nullable = false)
    private Long exploitationId;
    
    private String modele;
    private String etat; // ACTIF, EN_PANNE, EN_MAINTENANCE
    private Double debitMax;
    
    @Column(name = "derniere_mise_a_jour")
    private LocalDateTime derniereMiseAJour;
}
