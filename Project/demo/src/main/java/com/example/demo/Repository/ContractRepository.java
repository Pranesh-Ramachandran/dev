package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entitty.Contract;

public interface ContractRepository extends JpaRepository<Contract, Long> {
}
