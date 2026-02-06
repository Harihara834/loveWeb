package com.app.love.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.app.love.entity.Proposal;
import com.app.love.repository.ProposalRepository;

@Service
public class ProposalService {

    private final ProposalRepository repository;

    public ProposalService(ProposalRepository repository) {
        this.repository = repository;
    }

    // ----------------------------
    // CREATE PROPOSAL (User A)
    // ----------------------------
    public Proposal createProposal(String fromName,
                                   String toName,
                                   String message,
                                   String theme,
                                   String ringStyle) {

        Proposal proposal = Proposal.builder()
                .fromName(fromName)
                .toName(toName)
                .message(message)
                .theme(theme)
                .ringStyle(ringStyle)
                .build();

        return repository.save(proposal);
    }

    // ----------------------------
    // OPEN PROPOSAL (User B opens link)
    // ----------------------------
    // public Proposal getProposal(String id) {

    //     Proposal proposal = repository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("Proposal not found"));

    //     // mark first open time
    //     if (proposal.getOpenedAt() == null) {
    //         proposal.setOpenedAt(Instant.now());
    //         repository.save(proposal);
    //     }

    //     return proposal;
    // }
public Proposal getProposal(String token) {

    Proposal proposal = repository.findByShareToken(token)
            .orElseThrow(() -> new RuntimeException("Invalid or expired proposal link"));

    if (!proposal.isUnlocked()) {
        throw new RuntimeException("This proposal is locked. Payment required.");
    }

    if (proposal.getOpenedAt() == null) {
        proposal.setOpenedAt(Instant.now());
        repository.save(proposal);
    }

    return proposal;
}

    // ----------------------------
    // ANSWER PROPOSAL (YES / NO)
    // ----------------------------
    // public Proposal answerProposal(String id, String answer) {

    //     if (!answer.equalsIgnoreCase("YES") && !answer.equalsIgnoreCase("NO")) {
    //         throw new IllegalArgumentException("Answer must be YES or NO");
    //     }

    //     Proposal proposal = repository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("Proposal not found"));

    //     // prevent changing answer later
    //     if (proposal.getAnsweredAt() != null) {
    //         return proposal;
    //     }

    //     proposal.setAnswer(answer.toUpperCase());
    //     proposal.setAnsweredAt(Instant.now());

    //     return repository.save(proposal);
    // }

    public Proposal answerProposal(String token, String answer) {

    if (!answer.equalsIgnoreCase("YES") && !answer.equalsIgnoreCase("NO")) {
        throw new IllegalArgumentException("Answer must be YES or NO");
    }

    Proposal proposal = repository.findByShareToken(token)
            .orElseThrow(() -> new RuntimeException("Invalid or expired proposal link"));

    if (!proposal.isUnlocked()) {
        throw new RuntimeException("This proposal is locked.");
    }

    if (proposal.getAnsweredAt() != null) {
        return proposal;
    }

    proposal.setAnswer(answer.toUpperCase());
    proposal.setAnsweredAt(Instant.now());

    return repository.save(proposal);
}

    public Proposal openSharedProposal(String token) {

        Proposal proposal = repository.findByShareToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid or expired link"));

        if (!proposal.isUnlocked())
            throw new RuntimeException("This proposal is locked. Payment required.");

        // mark opened time
        if (proposal.getOpenedAt() == null) {
            proposal.setOpenedAt(Instant.now());
            repository.save(proposal);
        }

        return proposal;
    }

}
