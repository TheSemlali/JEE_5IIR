package com.example.spring_project1.services;

import com.example.spring_project1.dto.CompteDTO;
import com.example.spring_project1.entities.Compte;
import com.example.spring_project1.mappers.CompteMapper;
import com.example.spring_project1.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    @Override
    public CompteDTO saveCompte(CompteDTO compteDTO) {
        Compte compte = compteMapper.toEntity(compteDTO);
        Compte savedCompte = compteRepository.save(compte);
        return compteMapper.toDTO(savedCompte);
    }

    @Override
    public CompteDTO updateCompte(Long id, CompteDTO compteDTO) {
        Compte existingCompte = compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte non trouvé"));

        existingCompte.setNumeroCompte(compteDTO.getNumeroCompte());
        existingCompte.setProprietaire(compteDTO.getProprietaire());
        existingCompte.setSolde(compteDTO.getSolde());
        existingCompte.setType(compteDTO.getType());

        Compte updatedCompte = compteRepository.save(existingCompte);
        return compteMapper.toDTO(updatedCompte);
    }

    @Override
    public void deleteCompte(Long id) {
        compteRepository.deleteById(id);
    }

    @Override
    public CompteDTO getCompte(Long id) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte non trouvé"));
        return compteMapper.toDTO(compte);
    }

    @Override
    public CompteDTO getCompteByNumero(String numeroCompte) {
        Compte compte = compteRepository.findByNumeroCompte(numeroCompte);
        if (compte == null) {
            throw new RuntimeException("Compte non trouvé");
        }
        return compteMapper.toDTO(compte);
    }

    @Override
    public List<CompteDTO> getAllComptes() {
        return compteRepository.findAll()
                .stream()
                .map(compteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CompteDTO> getComptesByProprietaire(String proprietaire) {
        return compteRepository.findByProprietaire(proprietaire)
                .stream()
                .map(compteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CompteDTO> getComptesByType(Compte.TypeCompte type) {
        return compteRepository.findByType(type)
                .stream()
                .map(compteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void debiterCompte(String numeroCompte, double montant) {
        Compte compte = compteRepository.findByNumeroCompte(numeroCompte);
        if (compte == null) {
            throw new RuntimeException("Compte non trouvé");
        }
        if (compte.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant");
        }
        compte.setSolde(compte.getSolde() - montant);
        compteRepository.save(compte);
    }

    @Override
    public void crediterCompte(String numeroCompte, double montant) {
        Compte compte = compteRepository.findByNumeroCompte(numeroCompte);
        if (compte == null) {
            throw new RuntimeException("Compte non trouvé");
        }
        compte.setSolde(compte.getSolde() + montant);
        compteRepository.save(compte);
    }

    @Override
    public void transferer(String source, String destination, double montant) {
        debiterCompte(source, montant);
        crediterCompte(destination, montant);
    }
}