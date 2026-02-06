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
@Table(name = "memory_games")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemoryGame {

    @Id
    private String id;

    private String creatorName;
    private String partnerName;

    // Memory 1 - First Place
    private String placeImageUrl;
    private String placeStory;
    private String placeQuestion;
    private String placeAnswer;

    // Memory 2 - First Movie
    private String movieImageUrl;
    private String movieStory;
    private String movieQuestion;
    private String movieAnswer;

    // Memory 3 - First Gift
    private String giftImageUrl;
    private String giftStory;
    private String giftQuestion;
    private String giftAnswer;


    private Instant createdAt;
    private Instant playedAt;

    @PrePersist
    public void prePersist() {
        if (id == null) id = UUID.randomUUID().toString();
        createdAt = Instant.now();
    }
}
