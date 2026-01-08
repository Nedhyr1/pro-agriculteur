package com.agriculture.supervision.repositories;

import com.agriculture.supervision.entities.SupervisionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SupervisionLogRepository extends JpaRepository<SupervisionLog, Long> {
    
    List<SupervisionLog> findByEquipementId(Long equipementId);
    
    List<SupervisionLog> findByExploitationId(Long exploitationId);
    
    List<SupervisionLog> findByTypeEquipement(String typeEquipement);
    
    List<SupervisionLog> findBySeverite(String severite);
    
    List<SupervisionLog> findByTraite(boolean traite);
    
    @Query("SELECT sl FROM SupervisionLog sl WHERE sl.timestamp BETWEEN :startDate AND :endDate")
    List<SupervisionLog> findByPeriod(@Param("startDate") LocalDateTime startDate, 
                                      @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(sl) FROM SupervisionLog sl WHERE sl.typeEvent = :typeEvent AND sl.timestamp >= :since")
    Long countByEventTypeSince(@Param("typeEvent") String typeEvent, 
                               @Param("since") LocalDateTime since);
    
    @Query("SELECT sl FROM SupervisionLog sl WHERE sl.exploitationId = :exploitationId AND sl.severite = 'CRITICAL' AND sl.traite = false")
    List<SupervisionLog> findCriticalAlertsByExploitation(@Param("exploitationId") Long exploitationId);
}