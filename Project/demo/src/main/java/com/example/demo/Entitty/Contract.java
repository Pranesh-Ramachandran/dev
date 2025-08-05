package com.example.demo.Entitty;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "contracts")
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "freelancer_id")
    private User freelancer;

    private Long proposalId;
    private LocalDate startDate;
    private String paymentTerms;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        ACTIVE, COMPLETED, CANCELED
    }
}
