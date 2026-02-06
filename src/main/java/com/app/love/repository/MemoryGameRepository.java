package com.app.love.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.love.entity.MemoryGame;

public interface MemoryGameRepository extends JpaRepository<MemoryGame, String> {
}
