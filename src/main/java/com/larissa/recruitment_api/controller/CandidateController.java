package com.larissa.recruitment_api.controller;

import com.larissa.recruitment_api.entity.Candidate;
import com.larissa.recruitment_api.service.CandidateService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(
    origins = "http://localhost:5173"
)
@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService service;

    @GetMapping
    public List<Candidate> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Candidate findById(
            @PathVariable Long id
    ) {
        return service.findById(id);
    }

    @PostMapping
    public Candidate create(
            @RequestBody Candidate candidate
    ) {
        return service.create(candidate);
    }

    @PutMapping("/{id}")
    public Candidate update(
            @PathVariable Long id,
            @RequestBody Candidate candidate
    ) {
        return service.update(
                id,
                candidate
        );
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {
        service.delete(id);
    }

}
