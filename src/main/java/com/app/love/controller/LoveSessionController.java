package com.app.love.controller;

import com.app.love.entity.LoveSession;
import com.app.love.repository.LoveSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/session")
@CrossOrigin("*")
public class LoveSessionController {

    @Autowired
    private LoveSessionRepository repo;

    // STEP 1 — create love page
    @PostMapping("/create")
    public LoveSession create(@RequestBody LoveSession session) {

        session.setPaid(false);
        return repo.save(session);
    }
}
