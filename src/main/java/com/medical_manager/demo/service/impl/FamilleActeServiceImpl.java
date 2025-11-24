package com.medical_manager.demo.service.impl;

import com.medical_manager.demo.entity.Acte;
import com.medical_manager.demo.entity.FamilleActe;
import com.medical_manager.demo.entity.Pathologie;
import com.medical_manager.demo.repository.ActeRepository;
import com.medical_manager.demo.repository.FamilleActeRepository;
import com.medical_manager.demo.repository.PathologieRepository;
import com.medical_manager.demo.service.FamilleActeService;
import org.springframework.stereotype.Service;

@Service
public class FamilleActeServiceImpl implements FamilleActeService {

    private final FamilleActeRepository familleActeRepo;
    private final ActeRepository acteRepo;
    private final PathologieRepository pathoRepo;

    public FamilleActeServiceImpl(FamilleActeRepository familleActeRepo, ActeRepository acteRepo, PathologieRepository pathoRepo) {
        this.familleActeRepo = familleActeRepo;
        this.acteRepo = acteRepo;
        this.pathoRepo = pathoRepo;
    }

    @Override
    public FamilleActe ajouterFamilleActeEtActeAssocie(FamilleActe facte) {
        return familleActeRepo.save(facte);
    }

    @Override
    public void affecterActeAPathologie(String codeActe, String codePathologie) {
        Acte acte = acteRepo.findByCodeActe(codeActe);
        Pathologie pathologie = pathoRepo.findByCodePath(codePathologie);

        if (acte != null && pathologie != null && !pathologie.isArchive()) {
            // Add pathologie to acte (owning side)
            acte.getPathologies().add(pathologie);
            acteRepo.save(acte);  // persist join table
        }
    }

}
