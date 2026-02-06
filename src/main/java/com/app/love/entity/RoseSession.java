package com.app.love.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "rose_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoseSession {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false)
    private Integer roseFromA;

    @Column
    private Integer roseFromB;

    @Column(nullable = false)
    private Instant createdAt;

    @Column
    private Instant completedAt;

    @PrePersist
    public void prePersist() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
    }
}
