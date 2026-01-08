package com.agriculture.agriculteurservice.repositories;

import com.agriculture.agriculteurservice.entities.Agriculteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgriculteurRepository extends JpaRepository<Agriculteur, Long> {
}