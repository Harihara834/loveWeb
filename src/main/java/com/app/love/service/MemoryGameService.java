package com.app.love.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.app.love.dto.GuessRequest;
import com.app.love.dto.GuessResponse;
import com.app.love.entity.MemoryGame;
import com.app.love.repository.MemoryGameRepository;

@Service
public class MemoryGameService {

    private final MemoryGameRepository repository;

    public MemoryGameService(MemoryGameRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public MemoryGame create(MemoryGame game) {
        return repository.save(game);
    }

    // GET
    public MemoryGame get(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Memory game not found"));
    }

    // =========================
    // GUESS LOGIC (ROMANTIC MATCH)
    // =========================
    public GuessResponse checkGuess(String id, GuessRequest request) {

        MemoryGame game = get(id);

        String actual = "";
        String image = "";
        String story = "";
        String question = "";

        switch (request.getType().toUpperCase()) {

            case "PLACE" -> {
                actual = game.getPlaceAnswer();
                image = game.getPlaceImageUrl();
                story = game.getPlaceStory();
                question = game.getPlaceQuestion();
            }

            case "MOVIE" -> {
                actual = game.getMovieAnswer();
                image = game.getMovieImageUrl();
                story = game.getMovieStory();
                question = game.getMovieQuestion();
            }

            case "GIFT" -> {
                actual = game.getGiftAnswer();
                image = game.getGiftImageUrl();
                story = game.getGiftStory();
                question = game.getGiftQuestion();
            }

            default -> throw new RuntimeException("Invalid memory type");
        }

        boolean correct = isCorrect(actual, request.getGuess());

        // mark played only once
        if (game.getPlayedAt() == null) {
            game.setPlayedAt(Instant.now());
            repository.save(game);
        }

        String reaction = correct
                ? "You still remember 🥹❤️"
                : "You forgot… but I still cherish it 🤍";

        return GuessResponse.builder()
                .correct(correct)
                .actualAnswer(actual)
                .imageUrl(image)
                .story(story)
                .question(question)
                .reactionMessage(reaction)
                .build();
    }

    // =========================
    // SOFT MATCHING LOGIC
    // =========================
    private boolean isCorrect(String actual, String guess) {

        if (actual == null || guess == null) return false;

        actual = normalize(actual);
        guess = normalize(guess);

        // exact match
        if (actual.equals(guess)) return true;

        // partial match
        if (actual.contains(guess) || guess.contains(actual)) return true;

        // word match
        for (String word : actual.split(" ")) {
            if (guess.contains(word)) return true;
        }

        return false;
    }

    private String normalize(String text) {
        return text.toLowerCase().trim().replaceAll("[^a-z0-9 ]", "");
    }
}
