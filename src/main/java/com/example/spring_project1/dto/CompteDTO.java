package com.example.spring_project1.dto;

import com.example.spring_project1.entities.Compte;
import lombok.*;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteDTO {
    private Long id;
    private String numeroCompte;
    private String proprietaire;
    private double solde;
    private Compte.TypeCompte type;
    private Date dateCreation;
}