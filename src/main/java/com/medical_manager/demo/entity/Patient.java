package com.medical_manager.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPatient;

    @Enumerated(EnumType.STRING)
    private TypePieceldentite typePieceldentite;

    private String identifiantPieceldentite;
    private LocalDate dateEmission;
    private String nomP;
    private String prenomP;

    // Unidirectional ManyToMany: patient -> pathologies
    @ManyToMany
    @JoinTable(
            name = "patient_pathologie",
            joinColumns = @JoinColumn(name = "idPatient"),
            inverseJoinColumns = @JoinColumn(name = "idPath")
    )
    private List<Pathologie> pathologies = new ArrayList<>();

    // Getters & setters
    public Long getIdPatient() { return idPatient; }
    public void setIdPatient(Long idPatient) { this.idPatient = idPatient; }

    public TypePieceldentite getTypePieceldentite() { return typePieceldentite; }
    public void setTypePieceldentite(TypePieceldentite typePieceldentite) { this.typePieceldentite = typePieceldentite; }

    public String getIdentifiantPieceldentite() { return identifiantPieceldentite; }
    public void setIdentifiantPieceldentite(String identifiantPieceldentite) { this.identifiantPieceldentite = identifiantPieceldentite; }

    public LocalDate getDateEmission() { return dateEmission; }
    public void setDateEmission(LocalDate dateEmission) { this.dateEmission = dateEmission; }

    public String getNomP() { return nomP; }
    public void setNomP(String nomP) { this.nomP = nomP; }

    public String getPrenomP() { return prenomP; }
    public void setPrenomP(String prenomP) { this.prenomP = prenomP; }

    public List<Pathologie> getPathologies() { return pathologies; }
    public void setPathologies(List<Pathologie> pathologies) { this.pathologies = pathologies; }
}
