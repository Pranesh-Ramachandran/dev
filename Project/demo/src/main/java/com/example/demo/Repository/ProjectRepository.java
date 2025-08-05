package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entitty.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    
}