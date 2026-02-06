package com.app.love.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.app.love.entity.RoseLetter;
import com.app.love.repository.RoseLetterRepository;

@Service
public class RoseLetterService {

    private static final int MAX_WORDS = 500;

    private final RoseLetterRepository repository;

    public RoseLetterService(RoseLetterRepository repository) {
        this.repository = repository;
    }

    // --------------------
    // CREATE LETTER (User A)
    // --------------------
    public RoseLetter createLetter(String fromName, String toName, String letterText) {
        validateWordLimit(letterText);

        RoseLetter letter = RoseLetter.builder()
                .fromName(fromName)
                .toName(toName)
                .letterText(letterText)
                .totalSteps(8)
                .build();

        return repository.save(letter);
    }

    // --------------------
    // FETCH LETTER (User B)
    // --------------------
    public RoseLetter getLetter(String id) {
        RoseLetter letter = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rose letter not found"));

        // Track first open
        if (letter.getFirstOpenedAt() == null) {
            letter.setFirstOpenedAt(Instant.now());
            repository.save(letter);
        }

        return letter;
    }

    // --------------------
    // REVEAL ONE HEART STEP
    // --------------------
    public RoseLetter revealNextStep(String id) {
        RoseLetter letter = getLetter(id);

        if (letter.getRevealedSteps() < letter.getTotalSteps()) {
            letter.setRevealedSteps(letter.getRevealedSteps() + 1);

            if (letter.getRevealedSteps().equals(letter.getTotalSteps())) {
                letter.setFullyRevealedAt(Instant.now());
            }

            repository.save(letter);
        }

        return letter;
    }

    // --------------------
    // VALIDATION
    // --------------------
    private void validateWordLimit(String text) {
        int wordCount = text.trim().split("\\s+").length;
        if (wordCount > MAX_WORDS) {
            throw new IllegalArgumentException("Letter cannot exceed 500 words");
        }
    }

    public RoseLetter reactToLetter(String id, String reaction) {
        RoseLetter letter = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Letter not found"));

        letter.setReaction(reaction);
        return repository.save(letter);
    }

}
