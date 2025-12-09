package com.pubg.backend.entities;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "player_progression")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlayerProgression {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // @ManyToOne
    @Column(name = "game_id")
    private String game;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    private String country;
    private Integer level;
    private Integer rank;
    private Long gold;
    private Long cash;
    private Long gems;

    @Column(columnDefinition = "jsonb")
    private String rewards;
    
    @Column(name="last_saved_at")
    private OffsetDateTime lastSavedAt;
}
