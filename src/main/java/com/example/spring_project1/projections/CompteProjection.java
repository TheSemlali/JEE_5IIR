package com.example.spring_project1.projections;

import com.example.spring_project1.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "soldeOnly", types = Compte.class)
public interface CompteProjection {
    String getNumeroCompte();
    double getSolde();
}