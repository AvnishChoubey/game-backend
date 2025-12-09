package com.pubg.backend.entities;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "leaderboard_scores")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LeaderboardScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "player_progression_id")
    private PlayerProgression playerProgressionId;

    @JoinColumn(name = "game_id")
    private String game;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    private String country;
    private Integer score;
    private OffsetDateTime timestamp;
}
