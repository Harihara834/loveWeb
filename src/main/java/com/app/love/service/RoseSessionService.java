package com.app.love.service;

import org.springframework.stereotype.Service;

import com.app.love.entity.RoseSession;
import com.app.love.repository.RoseSessionRepository;

@Service
public class RoseSessionService {

    private final RoseSessionRepository repository;

    public RoseSessionService(RoseSessionRepository repository) {
        this.repository = repository;
    }

    // User A creates session
    public RoseSession create(Integer roseFromA) {
        RoseSession session = RoseSession.builder()
                .roseFromA(roseFromA)
                .build();
        return repository.save(session);
    }

    // Fetch session (User B opens link)
    public RoseSession get(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    // User B responds
    public RoseSession respond(String id, Integer roseFromB) {
        RoseSession session = get(id);

        if (session.getRoseFromB() != null) {
            throw new RuntimeException("Response already submitted");
        }

        session.setRoseFromB(roseFromB);
        session.setCompletedAt(java.time.Instant.now());

        return repository.save(session);
    }
}
