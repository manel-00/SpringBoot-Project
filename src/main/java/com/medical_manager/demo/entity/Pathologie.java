package com.medical_manager.demo.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Pathologie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPath;

    @Column(unique = true)
    private String codePath;

    private String libelle;
    private String description;
    private boolean archive = false;

    // Bidirectional ManyToMany with Acte. Acte is owning side (mappedBy = "pathologies")
    @ManyToMany(mappedBy = "pathologies")
    private List<Acte> actes = new ArrayList<>();

    // Getters & setters
    public Long getIdPath() { return idPath; }
    public void setIdPath(Long idPath) { this.idPath = idPath; }

    public String getCodePath() { return codePath; }
    public void setCodePath(String codePath) { this.codePath = codePath; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isArchive() { return archive; }
    public void setArchive(boolean archive) { this.archive = archive; }

    public List<Acte> getActes() { return actes; }
    public void setActes(List<Acte> actes) { this.actes = actes; }

    public boolean getArchive() {  return archive;
    }
}
