package com.agriculture.supervision.controllers;

import com.agriculture.supervision.entities.SupervisionLog;
import com.agriculture.supervision.services.SupervisionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/supervision")
public class SupervisionController {
    
    private final SupervisionService supervisionService;
    
    public SupervisionController(SupervisionService supervisionService) {
        this.supervisionService = supervisionService;
    }
    
    @GetMapping("/logs")
    public ResponseEntity<List<SupervisionLog>> getAllLogs() {
        List<SupervisionLog> logs = supervisionService.getAllLogs();
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/logs/exploitation/{exploitationId}")
    public ResponseEntity<List<SupervisionLog>> getLogsByExploitation(
            @PathVariable Long exploitationId) {
        List<SupervisionLog> logs = supervisionService.getLogsByExploitation(exploitationId);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/logs/critical")
    public ResponseEntity<List<SupervisionLog>> getCriticalLogs() {
        List<SupervisionLog> logs = supervisionService.getCriticalLogs();
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/logs/unprocessed")
    public ResponseEntity<List<SupervisionLog>> getUnprocessedLogs() {
        List<SupervisionLog> logs = supervisionService.getUnprocessedLogs();
        return ResponseEntity.ok(logs);
    }
    
    @PutMapping("/logs/{logId}/mark-processed")
    public ResponseEntity<SupervisionLog> markAsProcessed(@PathVariable Long logId) {
        SupervisionLog log = supervisionService.markAsProcessed(logId);
        return ResponseEntity.ok(log);
    }
    
    @GetMapping("/statistics/{eventType}")
    public ResponseEntity<Map<String, Object>> getEventStatistics(
            @PathVariable String eventType,
            @RequestParam(defaultValue = "24") int hours) {
        Long count = supervisionService.getStatistics(eventType, hours);
        
        Map<String, Object> response = new HashMap<>();
        response.put("eventType", eventType);
        response.put("hours", hours);
        response.put("count", count);
        response.put("unit", "événements");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "supervision-service");
        response.put("message", "Service de supervision opérationnel");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        
        // Statistiques
        dashboard.put("totalLogs", supervisionService.getAllLogs().size());
        dashboard.put("criticalLogs", supervisionService.getCriticalLogs().size());
        dashboard.put("unprocessedLogs", supervisionService.getUnprocessedLogs().size());
        
        // Dernières activités
        List<SupervisionLog> recentLogs = supervisionService.getAllLogs();
        if (recentLogs.size() > 10) {
            recentLogs = recentLogs.subList(0, 10);
        }
        dashboard.put("recentActivities", recentLogs);
        
        return ResponseEntity.ok(dashboard);
    }
}