package com.example.demo.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entitty.Milestone;
import com.example.demo.Repository.MilestoneRepository;

@RestController
@RequestMapping("/api/milestones")
public class MilestoneController {
    @Autowired
    private MilestoneRepository milestoneRepository;

    @GetMapping
    public List<Milestone> getAll() {
        return milestoneRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Milestone> getById(@PathVariable Long id) {
        return milestoneRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Milestone create(@RequestBody Milestone milestone) {
        return milestoneRepository.save(milestone);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Milestone> update(@PathVariable Long id, @RequestBody Milestone updated) {
        return milestoneRepository.findById(id).map(milestone -> {
            milestone.setDescription(updated.getDescription());
            milestone.setStatus(updated.getStatus());
            milestone.setContract(updated.getContract());
            return ResponseEntity.ok(milestoneRepository.save(milestone));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        milestoneRepository.deleteById(id);
    }
}

