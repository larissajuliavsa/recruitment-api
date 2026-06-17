package com.larissa.recruitment_api.service;

import com.larissa.recruitment_api.entity.Candidate;
import com.larissa.recruitment_api.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository repository;

    public List<Candidate> findAll() {
        return repository.findAll();
    }

    public Candidate findById(Long id) {
        return repository
                .findById(id)
                .orElseThrow();
    }

    public Candidate create(
            Candidate candidate
    ) {
        return repository.save(candidate);
    }

    public Candidate update(
            Long id,
            Candidate candidate
    ) {
        Candidate existing =
                repository.findById(id)
                .orElseThrow();

        existing.setName(
                candidate.getName());

        existing.setEmail(
                candidate.getEmail());

        existing.setPhone(
                candidate.getPhone());

        existing.setState(
                candidate.getState());

        existing.setTechnology(
                candidate.getTechnology());

        existing.setSeniority(
                candidate.getSeniority());

        existing.setFavorite(
                candidate.getFavorite());

        existing.setResumeName(
                candidate.getResumeName());

        existing.setResumeUrl(
                candidate.getResumeUrl());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}