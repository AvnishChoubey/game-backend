package com.pubg.backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pubg.backend.entities.LeaderboardScore;

@Repository
public interface LeaderboardScoreRepository extends JpaRepository<LeaderboardScore, UUID> {
    @Query("SELECT s FROM GameScore s JOIN FETCH s.player p WHERE s.gameId = :gameId AND p.country = :country ORDER BY s.score DESC")
    List<LeaderboardScore> findTopByGameIdAndCountryOrderByScoreDesc(@Param("gameId") String gameId, @Param("country") String country, Pageable pageable);
    
    @Query("SELECT s FROM LeaderboardScore s JOIN FETCH s.player p WHERE s.gameId = :gameId ORDER BY s.score DESC")
    List<LeaderboardScore> findTopByGameIdOrderByScoreDesc(@Param("gameId") String gameId, Pageable pageable);
}
