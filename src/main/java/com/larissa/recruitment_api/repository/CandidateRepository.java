package com.larissa.recruitment_api.repository;

import com.larissa.recruitment_api.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
}
