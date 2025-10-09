package com.example.spring_project1.repositories;

import com.example.spring_project1.entities.Compte;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void testSaveCompte() {
        Compte compte = Compte.builder()
                .numeroCompte("COMPTE001")
                .proprietaire("John Doe")
                .solde(1000.0)
                .type(Compte.TypeCompte.COURANT)
                .dateCreation(new Date())
                .build();

        Compte savedCompte = compteRepository.save(compte);

        assertNotNull(savedCompte.getId());
        assertEquals("COMPTE001", savedCompte.getNumeroCompte());
    }

    @Test
    void testFindAll() {
        compteRepository.save(Compte.builder()
                .numeroCompte("COMPTE002")
                .proprietaire("Jane Smith")
                .solde(2000.0)
                .type(Compte.TypeCompte.EPARGNE)
                .dateCreation(new Date())
                .build());

        List<Compte> comptes = compteRepository.findAll();
        assertFalse(comptes.isEmpty());
    }

    @Test
    void testFindByProprietaire() {
        compteRepository.save(Compte.builder()
                .numeroCompte("COMPTE003")
                .proprietaire("Alice Johnson")
                .solde(3000.0)
                .type(Compte.TypeCompte.COURANT)
                .dateCreation(new Date())
                .build());

        List<Compte> comptes = compteRepository.findByProprietaire("Alice Johnson");
        assertEquals(1, comptes.size());
    }
}