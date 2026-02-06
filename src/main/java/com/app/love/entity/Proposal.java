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
@Table(name = "proposals")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Proposal {

    @Id
    @Column(length = 36)
    private String id;

    private String fromName;
    private String toName;

    @Column(length = 600)
    private String message;

    // visual customization
    private String theme;      // sunset, night-sky, cafe, beach
    private String ringStyle;  // gold, diamond, silver

    // final decision
    private String answer; // YES / NO (null until answered)

    private Instant createdAt;
    private Instant openedAt;
    private Instant answeredAt;

    // -------- Payment Lock --------
    private boolean unlocked = false;
    private String razorpayOrderId;
    private String razorpayPaymentId;

    @Column(unique = true)
    private String shareToken;

    // Automatically generate ID & timestamp
    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }
        createdAt = Instant.now();
    }
}
