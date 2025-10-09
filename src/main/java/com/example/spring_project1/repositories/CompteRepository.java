package com.example.spring_project1.repositories;

import com.example.spring_project1.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.List;

@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, Long> {

    // Custom query methods
    List<Compte> findByProprietaire(String proprietaire);
    List<Compte> findByType(Compte.TypeCompte type);
    List<Compte> findBySoldeGreaterThan(double solde);
    Compte findByNumeroCompte(String numeroCompte);
}