package com.agriculture.agriculteurservice.controllers;

import com.agriculture.agriculteurservice.entities.Agriculteur;
import com.agriculture.agriculteurservice.entities.Exploitation;
import com.agriculture.agriculteurservice.services.AgriculteurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agriculteurs")
public class AgriculteurController {
    
    private final AgriculteurService agriculteurService;
    
    public AgriculteurController(AgriculteurService agriculteurService) {
        this.agriculteurService = agriculteurService;
    }
    
    @PostMapping
    public ResponseEntity<Agriculteur> createAgriculteur(@RequestBody Agriculteur agriculteur) {
        Agriculteur savedAgriculteur = agriculteurService.createAgriculteur(agriculteur);
        return new ResponseEntity<>(savedAgriculteur, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Agriculteur> getAgriculteur(@PathVariable Long id) {
        Agriculteur agriculteur = agriculteurService.getAgriculteur(id);
        return ResponseEntity.ok(agriculteur);
    }
    
    @GetMapping
    public ResponseEntity<List<Agriculteur>> getAllAgriculteurs() {
        List<Agriculteur> agriculteurs = agriculteurService.getAllAgriculteurs();
        return ResponseEntity.ok(agriculteurs);
    }
    
    @PostMapping("/{agriculteurId}/exploitations")
    public ResponseEntity<Exploitation> createExploitation(
            @PathVariable Long agriculteurId,
            @RequestBody Exploitation exploitation) {
        Exploitation savedExploitation = agriculteurService.createExploitation(agriculteurId, exploitation);
        return new ResponseEntity<>(savedExploitation, HttpStatus.CREATED);
    }
    
    @GetMapping("/{agriculteurId}/exploitations")
    public ResponseEntity<List<Exploitation>> getExploitations(@PathVariable Long agriculteurId) {
        List<Exploitation> exploitations = agriculteurService.getExploitationsByAgriculteur(agriculteurId);
        return ResponseEntity.ok(exploitations);
    }
    
    @GetMapping("/{agriculteurId}/equipements/{equipementId}/access")
    public ResponseEntity<Boolean> verifyEquipementAccess(
            @PathVariable Long agriculteurId,
            @PathVariable Long equipementId) {
        boolean hasAccess = agriculteurService.verifyEquipementAccess(agriculteurId, equipementId);
        return ResponseEntity.ok(hasAccess);
    }
}