package com.example.spring_project1.services;

import com.example.spring_project1.dto.CompteDTO;
import com.example.spring_project1.entities.Compte;
import java.util.List;

public interface CompteService {
    CompteDTO saveCompte(CompteDTO compteDTO);
    CompteDTO updateCompte(Long id, CompteDTO compteDTO);
    void deleteCompte(Long id);
    CompteDTO getCompte(Long id);
    CompteDTO getCompteByNumero(String numeroCompte);
    List<CompteDTO> getAllComptes();
    List<CompteDTO> getComptesByProprietaire(String proprietaire);
    List<CompteDTO> getComptesByType(Compte.TypeCompte type);
    void debiterCompte(String numeroCompte, double montant);
    void crediterCompte(String numeroCompte, double montant);
    void transferer(String source, String destination, double montant);
}