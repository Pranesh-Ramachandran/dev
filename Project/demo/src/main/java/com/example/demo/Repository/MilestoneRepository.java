package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entitty.Milestone;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {
}
