package com.agriculture.equipement.controllers;

import com.agriculture.equipement.entities.CapteurConnecte;
import com.agriculture.equipement.entities.PompeConnectee;
import com.agriculture.equipement.services.EquipementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@CrossOrigin(origins = "*")
public class EquipementController {

    private final EquipementService equipementService;

    public EquipementController(EquipementService equipementService) {
        this.equipementService = equipementService;
    }

    /* =======================
       🔐 Vérification accès
       ======================= */
    @GetMapping("/{equipementId}/verify-access/{agriculteurId}")
    public ResponseEntity<Boolean> verifyAccess(
            @PathVariable Long equipementId,
            @PathVariable Long agriculteurId) {

        boolean hasAccess = equipementService.verifyAccess(equipementId, agriculteurId);
        return ResponseEntity.ok(hasAccess);
    }

    /* =======================
       🚰 POMPES
       ======================= */

    @PostMapping("/pompes")
    public ResponseEntity<PompeConnectee> createPompe(@RequestBody PompeConnectee pompe) {
        PompeConnectee saved = equipementService.createPompe(pompe);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/pompes/{id}")
    public ResponseEntity<PompeConnectee> getPompe(@PathVariable Long id) {
        return ResponseEntity.ok(equipementService.getPompeById(id));
    }

    @GetMapping("/exploitations/{exploitationId}/pompes")
    public ResponseEntity<List<PompeConnectee>> getPompesByExploitation(
            @PathVariable Long exploitationId) {

        return ResponseEntity.ok(
                equipementService.getPompesByExploitation(exploitationId)
        );
    }

    @PutMapping("/pompes/{id}/etat")
    public ResponseEntity<Void> updatePompeEtat(
            @PathVariable Long id,
            @RequestParam String etat) {

        equipementService.updatePompeEtat(id, etat);
        return ResponseEntity.ok().build();
    }

    /* =======================
       🌡️ CAPTEURS
       ======================= */

    @PostMapping("/capteurs")
    public ResponseEntity<CapteurConnecte> createCapteur(@RequestBody CapteurConnecte capteur) {
        CapteurConnecte saved = equipementService.createCapteur(capteur);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/capteurs/{id}")
    public ResponseEntity<CapteurConnecte> getCapteur(@PathVariable Long id) {
        return ResponseEntity.ok(equipementService.getCapteurById(id));
    }

    @GetMapping("/exploitations/{exploitationId}/capteurs")
    public ResponseEntity<List<CapteurConnecte>> getCapteursByExploitation(
            @PathVariable Long exploitationId) {

        return ResponseEntity.ok(
                equipementService.getCapteursByExploitation(exploitationId)
        );
    }

    @PutMapping("/capteurs/{id}/communication")
    public ResponseEntity<Void> updateCapteurCommunication(@PathVariable Long id) {
        equipementService.updateCapteurCommunication(id);
        return ResponseEntity.ok().build();
    }
}
