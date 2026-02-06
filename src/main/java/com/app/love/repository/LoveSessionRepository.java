package com.app.love.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.love.entity.LoveSession;

@Repository
public interface LoveSessionRepository extends JpaRepository<LoveSession, Long> {

    // find shared romantic page using token
    Optional<LoveSession> findByShareToken(String shareToken);

    // used to verify payment order
    Optional<LoveSession> findByRazorpayOrderId(String razorpayOrderId);

}
