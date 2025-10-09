package com.example.spring_project1.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "comptes")
@Data // Lombok - generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok - generates no-args constructor
@AllArgsConstructor // Lombok - generates all-args constructor
@Builder // Lombok - generates builder pattern
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroCompte;

    @Column(nullable = false)
    private String proprietaire;

    private double solde;

    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    public enum TypeCompte {
        COURANT, EPARGNE, PROFESSIONNEL
    }
}