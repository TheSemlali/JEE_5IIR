package com.example.spring_project1.mappers;

import com.example.spring_project1.dto.CompteDTO;
import com.example.spring_project1.entities.Compte;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    public CompteDTO toDTO(Compte compte) {
        if (compte == null) {
            return null;
        }

        return CompteDTO.builder()
                .id(compte.getId())
                .numeroCompte(compte.getNumeroCompte())
                .proprietaire(compte.getProprietaire())
                .solde(compte.getSolde())
                .type(compte.getType())
                .dateCreation(compte.getDateCreation())
                .build();
    }

    public Compte toEntity(CompteDTO compteDTO) {
        if (compteDTO == null) {
            return null;
        }

        return Compte.builder()
                .id(compteDTO.getId())
                .numeroCompte(compteDTO.getNumeroCompte())
                .proprietaire(compteDTO.getProprietaire())
                .solde(compteDTO.getSolde())
                .type(compteDTO.getType())
                .dateCreation(compteDTO.getDateCreation())
                .build();
    }
}