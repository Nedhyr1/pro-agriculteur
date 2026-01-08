package com.agriculture.equipement.repositories;

import com.agriculture.equipement.entities.PompeConnectee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PompeConnecteeRepository extends JpaRepository<PompeConnectee, Long> {
    List<PompeConnectee> findByExploitationId(Long exploitationId);
}
