package com.app.love.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.app.love.entity.ChocolateSyncSession;
import com.app.love.repository.ChocolateSyncSessionRepository;

@Service
public class ChocolateSyncService {

    private final ChocolateSyncSessionRepository repo;

    public ChocolateSyncService(ChocolateSyncSessionRepository repo) {
        this.repo = repo;
    }

    // -----------------------------
    // CREATE SESSION (User A)
    // -----------------------------
    public ChocolateSyncSession create(String playerA) {

        ChocolateSyncSession session = ChocolateSyncSession.builder()
                .playerA(playerA)
                .build();

        return repo.save(session);
    }

    // -----------------------------
    // JOIN SESSION (User B)
    // -----------------------------
    public ChocolateSyncSession join(String id, String playerB) {
        ChocolateSyncSession s = get(id);

        if (s.getPlayerB() == null) {
            s.setPlayerB(playerB);
            repo.save(s);
        }

        return s;
    }

    // -----------------------------
    // START COUNTDOWN
    // Server decides the exact sync moment
    // -----------------------------
    public ChocolateSyncSession startCountdown(String id) {
        ChocolateSyncSession s = get(id);

        if (!s.getCountdownStarted()) {
            s.setCountdownStarted(true);
            s.setCountdownAt(Instant.now().plusSeconds(3)); // 3..2..1
            repo.save(s);
        }

        return s;
    }

    // -----------------------------
    // PLAYER SNAP
    // -----------------------------
    public ChocolateSyncSession snap(String id, String player, long tapTime) {

        ChocolateSyncSession s = get(id);

        if (Boolean.TRUE.equals(s.getFinished()))
            return s;

        if (player.equals("A")) {
            s.setPlayerATapTime(tapTime);
        } else {
            s.setPlayerBTapTime(tapTime);
        }

        // If both tapped → calculate compatibility
        if (s.getPlayerATapTime() != null && s.getPlayerBTapTime() != null) {
            int score = calculateScore(s.getPlayerATapTime(), s.getPlayerBTapTime());
            s.setCompatibilityScore(score);
            s.setFinished(true);
        }

        return repo.save(s);
    }

    // -----------------------------
    // SCORE CALCULATION
    // difference in milliseconds
    // -----------------------------
    private int calculateScore(long a, long b) {

        long diff = Math.abs(a - b);

        if (diff <= 50) return 100;
        if (diff <= 120) return 95;
        if (diff <= 200) return 90;
        if (diff <= 350) return 80;
        if (diff <= 500) return 70;
        if (diff <= 800) return 60;
        if (diff <= 1200) return 50;
        return 30;
    }

    // -----------------------------
    public ChocolateSyncSession get(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }
}
