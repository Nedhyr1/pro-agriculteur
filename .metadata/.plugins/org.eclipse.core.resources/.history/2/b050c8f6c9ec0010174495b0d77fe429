package com.agriculture.equipement.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "agriculteur-service", url = "http://localhost:8089")
public interface AgriculteurClient {
    
    @GetMapping("/api/agriculteurs/{agriculteurId}/equipements/{equipementId}/access")
    Boolean verifyAccess(@PathVariable Long agriculteurId, @PathVariable Long equipementId);
}