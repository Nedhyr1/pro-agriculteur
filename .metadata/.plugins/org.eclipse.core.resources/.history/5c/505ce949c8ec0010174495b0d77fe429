package com.agriculture.agriculteurservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agriculteurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Agriculteur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nom;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    private String telephone;
    private String role;
    
    @Column(name = "date_inscription")
    private LocalDate dateInscription;
    
    @OneToMany(mappedBy = "agriculteur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Exploitation> exploitations = new ArrayList<>();
}