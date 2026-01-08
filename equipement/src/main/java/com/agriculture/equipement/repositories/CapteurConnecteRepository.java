package com.agriculture.equipement.repositories;

import com.agriculture.equipement.entities.CapteurConnecte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CapteurConnecteRepository extends JpaRepository<CapteurConnecte, Long> {
    List<CapteurConnecte> findByExploitationId(Long exploitationId);
}
