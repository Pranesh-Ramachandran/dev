package com.example.demo.Entitty;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "client")
    private java.util.List<Project> projects;

    @OneToMany(mappedBy = "freelancer")
    private java.util.List<Proposal> proposals;

    @OneToMany(mappedBy = "freelancer")
    private java.util.List<Contract> contracts;

    @OneToMany(mappedBy = "reviewer")
    private java.util.List<Review> reviewsWritten;

    @OneToMany(mappedBy = "reviewee")
    private java.util.List<Review> reviewsReceived;

    public enum Role {

        ADMIN, CLIENT, FREELANCER
    }

    public Object map(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'map'");
    }
}
