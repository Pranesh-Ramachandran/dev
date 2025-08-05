package com.example.demo.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entitty.Proposal;
import com.example.demo.Repository.ProposalRepository;

@RestController
@RequestMapping("/proposals")
public class ProposalController {

    @Autowired
    private ProposalRepository proposalRepository;

    @GetMapping
    public List<Proposal> getAll() {
        return proposalRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proposal> getById(@PathVariable Long id) {
        return proposalRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Proposal create(@RequestBody Proposal proposal) {
        return proposalRepository.save(proposal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proposal> update(@PathVariable Long id, @RequestBody Proposal updated) {
        return proposalRepository.findById(id).map(proposal -> {
            proposal.setBidAmount(updated.getBidAmount());
            proposal.setStatus(updated.getStatus());
            proposal.setFreelancer(updated.getFreelancer());
            proposal.setProject(updated.getProject());
            return ResponseEntity.ok(proposalRepository.save(proposal));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        proposalRepository.deleteById(id);
    }
}