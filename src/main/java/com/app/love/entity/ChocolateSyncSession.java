package com.app.love.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chocolate_sync_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChocolateSyncSession {

    @Id
    private String id;

    // Players
    private String playerA;   // creator
    private String playerB;   // joiner

    // Countdown control
    private Boolean countdownStarted;
    private Instant countdownAt; // SERVER time when countdown begins

    // Tap timestamps (client sent, relative to server time)
    private Long playerATapTime;
    private Long playerBTapTime;

    // Result
    private Integer compatibilityScore;
    private Boolean finished;

    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        if (id == null) id = UUID.randomUUID().toString();
        createdAt = Instant.now();
        countdownStarted = false;
        finished = false;
    }
}
