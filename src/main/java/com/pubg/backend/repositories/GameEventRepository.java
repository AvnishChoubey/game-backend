package com.pubg.backend.repositories;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pubg.backend.entities.GameEvent;

public interface GameEventRepository extends JpaRepository<GameEvent, Long>{

    List<GameEvent> findActiveEvents(OffsetDateTime now);
        
}
