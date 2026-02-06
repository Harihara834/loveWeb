package com.app.love.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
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
@Table(name = "rose_letters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoseLetter {

    @Id
    @Column(length = 36)
    private String id;   // UUID for shareable link

    @Column(nullable = false)
    private String fromName;

    @Column(nullable = false)
    private String toName;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String letterText;

    // Heart-burst reveal logic
    @Column(nullable = false)
    private Integer totalSteps;     // e.g. 8 hearts

    @Column(nullable = false)
    private Integer revealedSteps;  // starts from 0

    // Tracking moments (optional but powerful)
    private Instant createdAt;
    private Instant firstOpenedAt;
    private Instant fullyRevealedAt;

    // Payment / premium readiness
    private Boolean isPremiumUnlocked;

    @Column(length = 10)
private String reaction;

    @PrePersist
    public void prePersist() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.revealedSteps = 0;
        this.totalSteps = 8; // default hearts
        this.isPremiumUnlocked = false;
    }
}
