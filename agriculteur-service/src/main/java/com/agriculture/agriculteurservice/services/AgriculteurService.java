package com.agriculture.agriculteurservice.services;

import com.agriculture.agriculteurservice.entities.Agriculteur;
import com.agriculture.agriculteurservice.entities.Exploitation;
import com.agriculture.agriculteurservice.repositories.AgriculteurRepository;
import com.agriculture.agriculteurservice.repositories.ExploitationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AgriculteurService {
    
    private final AgriculteurRepository agriculteurRepository;
    private final ExploitationRepository exploitationRepository;
    
    public AgriculteurService(AgriculteurRepository agriculteurRepository, 
                             ExploitationRepository exploitationRepository) {
        this.agriculteurRepository = agriculteurRepository;
        this.exploitationRepository = exploitationRepository;
    }
    
    public Agriculteur createAgriculteur(Agriculteur agriculteur) {
        agriculteur.setDateInscription(LocalDate.now());
        return agriculteurRepository.save(agriculteur);
    }
    
    public Agriculteur getAgriculteur(Long id) {
        return agriculteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agriculteur non trouvé avec id: " + id));
    }
    
    public List<Agriculteur> getAllAgriculteurs() {
        return agriculteurRepository.findAll();
    }
    
    public Exploitation createExploitation(Long agriculteurId, Exploitation exploitation) {
        Agriculteur agriculteur = getAgriculteur(agriculteurId);
        exploitation.setAgriculteur(agriculteur);
        return exploitationRepository.save(exploitation);
    }
    
    public List<Exploitation> getExploitationsByAgriculteur(Long agriculteurId) {
        return exploitationRepository.findByAgriculteurId(agriculteurId);
    }
    
    // Méthode pour vérifier les droits d'accès aux équipements
    public boolean verifyEquipementAccess(Long agriculteurId, Long equipementId) {
        // Logique de vérification des droits
        // Pour l'exemple, on vérifie si l'agriculteur existe
        return agriculteurRepository.existsById(agriculteurId);
    }
}