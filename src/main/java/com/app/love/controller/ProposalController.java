package com.app.love.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.love.dto.CreateProposalRequest;
import com.app.love.entity.Proposal;
import com.app.love.repository.ProposalRepository;
import com.app.love.service.ProposalService;

@RestController
@RequestMapping("/api/proposals")
@CrossOrigin
public class ProposalController {

    private final ProposalService service;

   
    private final ProposalRepository repo;

    public ProposalController(ProposalService service, ProposalRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    // -----------------------------------
    // CREATE PROPOSAL (User A)
    // -----------------------------------
    @PostMapping
    public ResponseEntity<Proposal> create(@RequestBody CreateProposalRequest request) {

        Proposal created = service.createProposal(
                request.getFromName(),
                request.getToName(),
                request.getMessage(),
                request.getTheme(),
                request.getRingStyle()
        );

        return ResponseEntity.ok(created);
    }


    // -----------------------------------
    // OPEN PROPOSAL (User B)
    // -----------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Proposal> get(@PathVariable String id) {
        return ResponseEntity.ok(service.getProposal(id));
    }

    // -----------------------------------
    // ANSWER PROPOSAL (YES / NO)
    // -----------------------------------
    // @PostMapping("/{id}/answer")
    // public ResponseEntity<Proposal> answer(
    //         @PathVariable String id,
    //         @RequestParam String value
    // ) {
    //     return ResponseEntity.ok(service.answerProposal(id, value));
    // }

    @GetMapping("/open/{token}")
    public ResponseEntity<Proposal> openShared(@PathVariable String token) {
        return ResponseEntity.ok(service.openSharedProposal(token));
    }

    @GetMapping("/api/proposals/{token}")
public Proposal getProposal(@PathVariable String token) {
    return repo.findByShareToken(token)
            .orElseThrow(() -> new RuntimeException("Proposal not found"));
}

// @PostMapping("/api/proposals/{token}/answer")
// public void answer(@PathVariable String token, @RequestParam String value) {

//     Proposal proposal = repo.findByShareToken(token)
//         .orElseThrow(() -> new RuntimeException("Proposal not found"));

//     proposal.setAnswer(value);
//     repo.save(proposal);
// }

@PostMapping("/share/{token}/answer")
    public ResponseEntity<Proposal> answer(
            @PathVariable String token,
            @RequestParam String value
    ) {
        return ResponseEntity.ok(service.answerProposal(token, value));
    }

}
