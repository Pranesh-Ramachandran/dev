package com.example.demo.Controller;
import java.util.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entitty.Contract;
import com.example.demo.Repository.ContractRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {
    @Autowired
    private ContractRepository contractRepository;

    @GetMapping
    public List<Contract> getAll() {
        return contractRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contract> getById(@PathVariable Long id) {
        return contractRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contract create(@RequestBody Contract contract) {
        return contractRepository.save(contract);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contract> update(@PathVariable Long id, @RequestBody Contract updated) {
        return contractRepository.findById(id).map(contract -> {
            contract.setStatus(updated.getStatus());
            contract.setFreelancer(updated.getFreelancer());
            contract.setProject(updated.getProject());
            return ResponseEntity.ok(contractRepository.save(contract));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        contractRepository.deleteById(id);
    }
}

