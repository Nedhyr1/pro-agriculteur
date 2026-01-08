package com.agriculture.equipement.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "capteurs_connectes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CapteurConnecte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;
    // TEMPERATURE | HUMIDITE | SOL

    @Column(name = "exploitation_id", nullable = false)
    private Long exploitationId;

    private Double batterie; // %

    @Column(name = "derniere_communication")
    private LocalDateTime derniereCommunication;

    @PrePersist
    @PreUpdate
    public void updateCommunication() {
        this.derniereCommunication = LocalDateTime.now();
    }
}
