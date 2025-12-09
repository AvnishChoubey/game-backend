package com.pubg.backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;

@Entity
@Table(name = "game_events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private OffsetDateTime startTime;

    @Column(nullable = false)
    private OffsetDateTime endTime;

    @Column(columnDefinition = "TEXT")
    private String configJson; // JSON string for rewards, eligibility, etc.

    // Helper to check if active
    @Transient
    public boolean isActive() {
        OffsetDateTime now = OffsetDateTime.now();
        return now.isAfter(startTime) && now.isBefore(endTime);
    }
}
