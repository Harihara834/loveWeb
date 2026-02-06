package com.app.love.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.love.entity.LoveSession;
import com.app.love.repository.LoveSessionRepository;

@Service
public class LoveSessionService {

    @Autowired
    private LoveSessionRepository repo;

    // generate share link after payment
    public String unlockSession(Long sessionId, String paymentId) {

        LoveSession session = repo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        session.setPaid(true);
        session.setRazorpayPaymentId(paymentId);

        // generate romantic link token
        String token = UUID.randomUUID().toString().substring(0, 10);
        session.setShareToken(token);

        repo.save(session);

        return "https://lovenest.site/love/" + token;
    }
}
