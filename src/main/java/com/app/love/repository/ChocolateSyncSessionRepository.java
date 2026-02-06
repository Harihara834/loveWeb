package com.app.love.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.love.entity.ChocolateSyncSession;

public interface ChocolateSyncSessionRepository extends JpaRepository<ChocolateSyncSession, String> {
}
