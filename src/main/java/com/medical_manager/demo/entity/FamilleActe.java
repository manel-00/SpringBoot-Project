package com.medical_manager.demo.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
@Entity
public class FamilleActe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFA;

    @Column(unique = true)
    private String codeFA;

    private String libelle;
    private String description;

    @OneToMany(mappedBy = "familleActe", cascade = CascadeType.PERSIST)
    private List<Acte> actes = new ArrayList<>();

    // Getters & setters
    public Long getIdFA() { return idFA; }
    public void setIdFA(Long idFA) { this.idFA = idFA; }

    public String getCodeFA() { return codeFA; }
    public void setCodeFA(String codeFA) { this.codeFA = codeFA; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Acte> getActes() { return actes; }
    public void setActes(List<Acte> actes) {
        this.actes = actes;
        // Important: set parent for each Acte
        for (Acte a : actes) {
            a.setFamilleActe(this);
        }
    }
}