package com.medical_manager.demo.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Acte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idActe;

    @Column(unique = true)
    private String codeActe;

    private int cotationActe;
    private float prixUnitaireActe;
    private String designationActe;

    // ManyToOne -> FamilleActe
    @ManyToOne
    @JoinColumn(name = "famille_id")
    private FamilleActe familleActe;

    // Owning side of ManyToMany with Pathologie
    @ManyToMany
    @JoinTable(
            name = "acte_pathologie",
            joinColumns = @JoinColumn(name = "idActe"),
            inverseJoinColumns = @JoinColumn(name = "idPath")
    )
    private List<Pathologie> pathologies = new ArrayList<>();

    // Getters & setters
    public Long getIdActe() { return idActe; }
    public void setIdActe(Long idActe) { this.idActe = idActe; }

    public String getCodeActe() { return codeActe; }
    public void setCodeActe(String codeActe) { this.codeActe = codeActe; }

    public int getCotationActe() { return cotationActe; }
    public void setCotationActe(int cotationActe) { this.cotationActe = cotationActe; }

    public float getPrixUnitaireActe() { return prixUnitaireActe; }
    public void setPrixUnitaireActe(float prixUnitaireActe) { this.prixUnitaireActe = prixUnitaireActe; }

    public String getDesignationActe() { return designationActe; }
    public void setDesignationActe(String designationActe) { this.designationActe = designationActe; }

    public FamilleActe getFamilleActe() { return familleActe; }
    public void setFamilleActe(FamilleActe familleActe) { this.familleActe = familleActe; }

    public List<Pathologie> getPathologies() { return pathologies; }
    public void setPathologies(List<Pathologie> pathologies) { this.pathologies = pathologies; }
}
