package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entitty.Proposal;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {
}
