package com.app.love.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.app.love.entity.Proposal;

@Repository
public interface ProposalRepository extends JpaRepository<Proposal, String> {

    Optional<Proposal> findByShareToken(String shareToken);

}
