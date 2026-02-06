package com.app.love.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.love.entity.RoseLetter;

public interface RoseLetterRepository extends JpaRepository<RoseLetter, String> {
}
