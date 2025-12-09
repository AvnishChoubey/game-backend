package com.pubg.backend.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pubg.backend.entities.PlayerProgression;

@Repository
public interface PlayerProgressionRepository extends JpaRepository<PlayerProgression, UUID> {
    Optional<PlayerProgression> findByPlayerIdAndGameId(Long playerId, String gameId);
}
