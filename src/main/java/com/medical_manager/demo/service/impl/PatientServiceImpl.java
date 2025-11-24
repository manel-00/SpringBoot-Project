package com.medical_manager.demo.service.impl;

import com.medical_manager.demo.entity.Patient;
import com.medical_manager.demo.entity.Pathologie;
import com.medical_manager.demo.repository.PathologieRepository;
import com.medical_manager.demo.repository.PatientRepository;
import com.medical_manager.demo.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepo;
    private final PathologieRepository pathRepo;

    public PatientServiceImpl(PatientRepository patientRepo, PathologieRepository pathRepo) {
        this.patientRepo = patientRepo;
        this.pathRepo = pathRepo;
    }

    @Override
    public Patient ajouterPatientEtAffecterAPathologie(Patient p, String codePath) {
        Pathologie path = pathRepo.findByCodePath(codePath);
        if (path != null) {
            p.getPathologies().add(path);
        }
        return patientRepo.save(p);
    }

    @Override
    public Iterable<Patient> getAllPatients() {
        return patientRepo.findAll();
    }
}
