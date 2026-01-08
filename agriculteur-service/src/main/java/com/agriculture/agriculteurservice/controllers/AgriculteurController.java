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
@CrossOrigin(origins = "http://localhost:4200") // Angular
public class AgriculteurController {

    private final AgriculteurService agriculteurService;

    public AgriculteurController(AgriculteurService agriculteurService) {
        this.agriculteurService = agriculteurService;
    }

    // =========================
    // ✅ CREATE AGRICULTEUR + EXPLOITATIONS
    // =========================
    @PostMapping
    public ResponseEntity<Agriculteur> createAgriculteur(
            @RequestBody Agriculteur agriculteur) {

        // 🔥 Lier chaque exploitation à l'agriculteur
        if (agriculteur.getExploitations() != null) {
            agriculteur.getExploitations()
                    .forEach(exp -> exp.setAgriculteur(agriculteur));
        }

        Agriculteur savedAgriculteur =
                agriculteurService.createAgriculteur(agriculteur);

        return new ResponseEntity<>(savedAgriculteur, HttpStatus.CREATED);
    }

    // =========================
    // ✅ GET AGRICULTEUR BY ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Agriculteur> getAgriculteur(
            @PathVariable Long id) {

        Agriculteur agriculteur =
                agriculteurService.getAgriculteur(id);

        return ResponseEntity.ok(agriculteur);
    }

    // =========================
    // ✅ GET ALL AGRICULTEURS
    // =========================
    @GetMapping
    public ResponseEntity<List<Agriculteur>> getAllAgriculteurs() {

        List<Agriculteur> agriculteurs =
                agriculteurService.getAllAgriculteurs();

        return ResponseEntity.ok(agriculteurs);
    }

    // =========================
    // ✅ ADD EXPLOITATION TO AGRICULTEUR
    // =========================
    @PostMapping("/{agriculteurId}/exploitations")
    public ResponseEntity<Exploitation> addExploitation(
            @PathVariable Long agriculteurId,
            @RequestBody Exploitation exploitation) {

        Exploitation savedExploitation =
                agriculteurService.createExploitation(
                        agriculteurId, exploitation);

        return new ResponseEntity<>(savedExploitation, HttpStatus.CREATED);
    }

    // =========================
    // ✅ GET EXPLOITATIONS BY AGRICULTEUR
    // =========================
    @GetMapping("/{agriculteurId}/exploitations")
    public ResponseEntity<List<Exploitation>> getExploitations(
            @PathVariable Long agriculteurId) {

        List<Exploitation> exploitations =
                agriculteurService.getExploitationsByAgriculteur(agriculteurId);

        return ResponseEntity.ok(exploitations);
    }

    // =========================
    // ✅ VERIFY EQUIPEMENT ACCESS
    // =========================
    @GetMapping("/{agriculteurId}/equipements/{equipementId}/access")
    public ResponseEntity<Boolean> verifyEquipementAccess(
            @PathVariable Long agriculteurId,
            @PathVariable Long equipementId) {

        boolean hasAccess =
                agriculteurService.verifyEquipementAccess(
                        agriculteurId, equipementId);

        return ResponseEntity.ok(hasAccess);
    }
}
