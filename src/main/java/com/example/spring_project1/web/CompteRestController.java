package com.example.spring_project1.web;

import com.example.spring_project1.dto.CompteDTO;
import com.example.spring_project1.entities.Compte;
import com.example.spring_project1.services.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CompteRestController {

    private final CompteService compteService;

    @PostMapping
    public ResponseEntity<CompteDTO> createCompte(@RequestBody CompteDTO compteDTO) {
        CompteDTO savedCompte = compteService.saveCompte(compteDTO);
        return new ResponseEntity<>(savedCompte, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompteDTO> updateCompte(@PathVariable Long id, @RequestBody CompteDTO compteDTO) {
        CompteDTO updatedCompte = compteService.updateCompte(id, compteDTO);
        return ResponseEntity.ok(updatedCompte);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompte(@PathVariable Long id) {
        compteService.deleteCompte(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompteDTO> getCompte(@PathVariable Long id) {
        CompteDTO compte = compteService.getCompte(id);
        return ResponseEntity.ok(compte);
    }

    @GetMapping("/numero/{numeroCompte}")
    public ResponseEntity<CompteDTO> getCompteByNumero(@PathVariable String numeroCompte) {
        CompteDTO compte = compteService.getCompteByNumero(numeroCompte);
        return ResponseEntity.ok(compte);
    }

    @GetMapping
    public ResponseEntity<List<CompteDTO>> getAllComptes() {
        List<CompteDTO> comptes = compteService.getAllComptes();
        return ResponseEntity.ok(comptes);
    }

    @GetMapping("/proprietaire/{proprietaire}")
    public ResponseEntity<List<CompteDTO>> getComptesByProprietaire(@PathVariable String proprietaire) {
        List<CompteDTO> comptes = compteService.getComptesByProprietaire(proprietaire);
        return ResponseEntity.ok(comptes);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<CompteDTO>> getComptesByType(@PathVariable Compte.TypeCompte type) {
        List<CompteDTO> comptes = compteService.getComptesByType(type);
        return ResponseEntity.ok(comptes);
    }

    @PostMapping("/{numeroCompte}/debiter")
    public ResponseEntity<Void> debiterCompte(@PathVariable String numeroCompte, @RequestParam double montant) {
        compteService.debiterCompte(numeroCompte, montant);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{numeroCompte}/crediter")
    public ResponseEntity<Void> crediterCompte(@PathVariable String numeroCompte, @RequestParam double montant) {
        compteService.crediterCompte(numeroCompte, montant);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/transferer")
    public ResponseEntity<Void> transferer(@RequestParam String source,
                                           @RequestParam String destination,
                                           @RequestParam double montant) {
        compteService.transferer(source, destination, montant);
        return ResponseEntity.ok().build();
    }
}