package com.app.love.controller;

import org.springframework.web.bind.annotation.*;

import com.app.love.dto.CreateMemoryGameRequest;
import com.app.love.dto.GuessRequest;
import com.app.love.dto.GuessResponse;
import com.app.love.entity.MemoryGame;
import com.app.love.service.MemoryGameService;

@RestController
@RequestMapping("/api/memory-games")
@CrossOrigin
public class MemoryGameController {

    private final MemoryGameService service;

    public MemoryGameController(MemoryGameService service) {
        this.service = service;
    }

    // =========================
    // CREATE MEMORY GAME
    // =========================
    @PostMapping
    public MemoryGame create(@RequestBody CreateMemoryGameRequest req) {

        MemoryGame game = MemoryGame.builder()
                .creatorName(req.getCreatorName())
                .partnerName(req.getPartnerName())

                // PLACE
                .placeImageUrl(req.getPlaceImageUrl())
                .placeStory(req.getPlaceStory())
                .placeQuestion(req.getPlaceQuestion())
                .placeAnswer(req.getPlaceAnswer())

                // MOVIE
                .movieImageUrl(req.getMovieImageUrl())
                .movieStory(req.getMovieStory())
                .movieQuestion(req.getMovieQuestion())
                .movieAnswer(req.getMovieAnswer())

                // GIFT
                .giftImageUrl(req.getGiftImageUrl())
                .giftStory(req.getGiftStory())
                .giftQuestion(req.getGiftQuestion())
                .giftAnswer(req.getGiftAnswer())

                .build();

        return service.create(game);
    }

    // =========================
    // GET GAME
    // =========================
    @GetMapping("/{id}")
    public MemoryGame get(@PathVariable String id) {
        return service.get(id);
    }

    // =========================
    // GUESS ANSWER
    // =========================
    @PostMapping("/{id}/guess")
    public GuessResponse guess(@PathVariable String id, @RequestBody GuessRequest req) {
        return service.checkGuess(id, req);
    }
}
