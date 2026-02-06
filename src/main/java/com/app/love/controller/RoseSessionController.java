package com.app.love.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.love.entity.RoseSession;
import com.app.love.service.RoseSessionService;

@RestController
@RequestMapping("/api/rose-sessions")
@CrossOrigin
public class RoseSessionController {

    private final RoseSessionService service;

    public RoseSessionController(RoseSessionService service) {
        this.service = service;
    }

    // User A
    @PostMapping
    public RoseSession create(@RequestParam Integer roseFromA) {
        return service.create(roseFromA);
    }

    // User B opens invite
    @GetMapping("/{id}")
    public RoseSession get(@PathVariable String id) {
        return service.get(id);
    }

    // User B responds
    @PutMapping("/{id}")
    public RoseSession respond(
            @PathVariable String id,
            @RequestParam Integer roseFromB
    ) {
        return service.respond(id, roseFromB);
    }
}
