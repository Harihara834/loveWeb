package com.app.love.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.love.entity.RoseSession;

public interface RoseSessionRepository extends JpaRepository<RoseSession, String> {
}
