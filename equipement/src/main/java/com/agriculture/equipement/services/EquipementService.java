package com.agriculture.equipement.services;

import com.agriculture.equipement.clients.AgriculteurClient;
import com.agriculture.equipement.entities.CapteurConnecte;
import com.agriculture.equipement.entities.PompeConnectee;
import com.agriculture.equipement.events.EquipementEvent;
import com.agriculture.equipement.events.EquipementEventPublisher;
import com.agriculture.equipement.repositories.CapteurConnecteRepository;
import com.agriculture.equipement.repositories.PompeConnecteeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class EquipementService {
    
    private final PompeConnecteeRepository pompeRepository;
    private final CapteurConnecteRepository capteurRepository;
    private final AgriculteurClient agriculteurClient;
    private final EquipementEventPublisher eventPublisher;
    
    public EquipementService(PompeConnecteeRepository pompeRepository,
                            CapteurConnecteRepository capteurRepository,
                            AgriculteurClient agriculteurClient,
                            EquipementEventPublisher eventPublisher) {
        this.pompeRepository = pompeRepository;
        this.capteurRepository = capteurRepository;
        this.agriculteurClient = agriculteurClient;
        this.eventPublisher = eventPublisher;
    }
    
    // Communication synchrone : vérifier les droits
    public boolean verifyAccess(Long equipementId, Long agriculteurId) {
        System.out.println("=== DEBUG START ===");
        System.out.println("Équipement ID: " + equipementId);
        System.out.println("Agriculteur ID: " + agriculteurId);
        
        try {
            System.out.println("Avant appel Feign...");
            Boolean access = agriculteurClient.verifyAccess(agriculteurId, equipementId);
            System.out.println("Après appel Feign, résultat: " + access);
            
            boolean result = access != null && access;
            System.out.println("=== DEBUG END - Résultat: " + result + " ===");
            return result;
            
        } catch (Exception e) {
            System.out.println("❌ ERREUR Feign: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // Méthodes pour Pompes
    public PompeConnectee createPompe(PompeConnectee pompe) {
        pompe.setDerniereMiseAJour(LocalDateTime.now());
        PompeConnectee savedPompe = pompeRepository.save(pompe);
        
        // Publication asynchrone d'événement
        publishEvent(savedPompe.getId(), "POMPE", "CREATION", null, savedPompe.getEtat(), 
                    null, savedPompe.getExploitationId());
        
        return savedPompe;
    }
    
    public void updatePompeEtat(Long pompeId, String nouvelEtat) {
        PompeConnectee pompe = pompeRepository.findById(pompeId)
                .orElseThrow(() -> new RuntimeException("Pompe non trouvée"));
        
        String ancienEtat = pompe.getEtat();
        pompe.setEtat(nouvelEtat);
        pompe.setDerniereMiseAJour(LocalDateTime.now());
        pompeRepository.save(pompe);
        
        // Publication asynchrone d'événement
        publishEvent(pompeId, "POMPE", "ETAT_CHANGE", ancienEtat, nouvelEtat, 
                    null, pompe.getExploitationId());
    }
    
    // Méthodes pour Capteurs
    public CapteurConnecte createCapteur(CapteurConnecte capteur) {
        capteur.setDerniereCommunication(LocalDateTime.now());
        CapteurConnecte savedCapteur = capteurRepository.save(capteur);
        
        // Publication asynchrone d'événement
        publishEvent(savedCapteur.getId(), "CAPTEUR", "CREATION", null, "ACTIF", 
                    savedCapteur.getBatterie(), savedCapteur.getExploitationId());
        
        return savedCapteur;
    }
    
    public void updateCapteurCommunication(Long capteurId) {
        CapteurConnecte capteur = capteurRepository.findById(capteurId)
                .orElseThrow(() -> new RuntimeException("Capteur non trouvé"));
        
        capteur.setDerniereCommunication(LocalDateTime.now());
        capteurRepository.save(capteur);
        
        // Vérifier batterie basse
        if (capteur.getBatterie() < 20.0) {
            publishEvent(capteurId, "CAPTEUR", "BATTERIE_LOW", null, null, 
                        capteur.getBatterie(), capteur.getExploitationId());
        }
    }
    
    // Méthode privée pour publier les événements
    private void publishEvent(Long equipementId, String typeEquipement, String typeEvent,
                             String ancienEtat, String nouvelEtat, Double batterieNiveau,
                             Long exploitationId) {
        EquipementEvent event = new EquipementEvent(
            equipementId,
            typeEquipement,
            typeEvent,
            ancienEtat,
            nouvelEtat,
            batterieNiveau,
            LocalDateTime.now(),
            exploitationId
        );
        eventPublisher.publishEvent(event);
    }
    
    // Getters
    public PompeConnectee getPompeById(Long id) {
        return pompeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pompe non trouvée"));
    }
    
    public CapteurConnecte getCapteurById(Long id) {
        return capteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Capteur non trouvé"));
    }
    
    public List<PompeConnectee> getPompesByExploitation(Long exploitationId) {
        return pompeRepository.findByExploitationId(exploitationId);
    }
    
    public List<CapteurConnecte> getCapteursByExploitation(Long exploitationId) {
        return capteurRepository.findByExploitationId(exploitationId);
    }
    
}
