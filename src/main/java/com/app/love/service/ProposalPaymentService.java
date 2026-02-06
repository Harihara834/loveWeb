package com.app.love.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.app.love.entity.Proposal;
import com.app.love.repository.ProposalRepository;

@Service
public class ProposalPaymentService {

    @Autowired
    private ProposalRepository repo;

    @Value("${app.base-url}")
    private String baseUrl;

    public String unlockAfterPayment(String proposalId, String paymentId) {

        Proposal proposal = repo.findById(proposalId)
                .orElseThrow(() -> new RuntimeException("Proposal not found"));

        // mark as paid
        proposal.setUnlocked(true);
        proposal.setRazorpayPaymentId(paymentId);

        // generate share token
        String token = UUID.randomUUID().toString().substring(0, 10);
        proposal.setShareToken(token);

        repo.save(proposal);

        // return frontend link
        return baseUrl + "/games/day2/propose/" + token;
    }
}
