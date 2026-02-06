package com.app.love.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.love.dto.CreateRoseLetterRequest;
import com.app.love.entity.RoseLetter;
import com.app.love.service.RoseLetterService;

@RestController
@RequestMapping("/api/rose-letters")
@CrossOrigin
public class RoseLetterController {

    private final RoseLetterService service;

    public RoseLetterController(RoseLetterService service) {
        this.service = service;
    }

    // --------------------
    // CREATE LETTER (User A)
    // --------------------
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateRoseLetterRequest request) {
        try {
            RoseLetter letter = service.createLetter(
                    request.getFromName(),
                    request.getToName(),
                    request.getLetterText()
            );
            return ResponseEntity.ok(letter);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    // --------------------
    // GET LETTER (User B)
    // --------------------
    @GetMapping("/{id}")
    public ResponseEntity<RoseLetter> get(@PathVariable String id) {
        return ResponseEntity.ok(service.getLetter(id));
    }

    // --------------------
    // REVEAL HEART STEP
    // --------------------
    @PostMapping("/{id}/reveal")
    public ResponseEntity<RoseLetter> reveal(@PathVariable String id) {
        return ResponseEntity.ok(service.revealNextStep(id));
    }

    @PostMapping("/{id}/react")
    public ResponseEntity<RoseLetter> react(
            @PathVariable String id,
            @RequestBody java.util.Map<String, String> body) {

        String reaction = body.get("reaction");
        return ResponseEntity.ok(service.reactToLetter(id, reaction));
    }

}
