package com.app.love.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.love.entity.ChocolateSyncSession;
import com.app.love.service.ChocolateSyncService;

@RestController
@RequestMapping("/api/chocolate-sync")
@CrossOrigin
public class ChocolateSyncController {

    private final ChocolateSyncService service;

    public ChocolateSyncController(ChocolateSyncService service) {
        this.service = service;
    }

    // ---------------------------------
    // 1️⃣ CREATE SESSION (User A)
    // ---------------------------------
    @PostMapping("/create")
    public ChocolateSyncSession create(@RequestParam String playerA) {
        return service.create(playerA);
    }

    // ---------------------------------
    // 2️⃣ JOIN SESSION (User B)
    // ---------------------------------
    @PostMapping("/{id}/join")
    public ChocolateSyncSession join(
            @PathVariable String id,
            @RequestParam String playerB
    ) {
        return service.join(id, playerB);
    }

    // ---------------------------------
    // 3️⃣ START COUNTDOWN
    // Server defines sync moment
    // ---------------------------------
    @PostMapping("/{id}/start")
    public ChocolateSyncSession start(@PathVariable String id) {
        return service.startCountdown(id);
    }

    // ---------------------------------
    // 4️⃣ SNAP ACTION
    // send tap timestamp (ms)
    // ---------------------------------
    @PostMapping("/{id}/snap")
    public ChocolateSyncSession snap(
            @PathVariable String id,
            @RequestParam String player,
            @RequestParam long time
    ) {
        return service.snap(id, player, time);
    }

    // ---------------------------------
    // 5️⃣ GET SESSION STATE
    // polling endpoint
    // ---------------------------------
    @GetMapping("/{id}")
    public ChocolateSyncSession get(@PathVariable String id) {
        return service.get(id);
    }
}
