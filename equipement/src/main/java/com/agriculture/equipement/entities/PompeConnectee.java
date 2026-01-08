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

    @Column(nullable = false)
    private String modele;

    @Column(nullable = false)
    private String etat; 
    // ACTIF | EN_PANNE | EN_MAINTENANCE

    @Column(name = "debit_max")
    private Double debitMax;

    @Column(name = "derniere_mise_a_jour")
    private LocalDateTime derniereMiseAJour;

    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.derniereMiseAJour = LocalDateTime.now();
    }
}
