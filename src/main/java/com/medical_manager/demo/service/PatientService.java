package com.medical_manager.demo.service;

import com.medical_manager.demo.entity.Patient;

public interface PatientService {
    Patient ajouterPatientEtAffecterAPathologie(Patient p, String codePath);

    Iterable<Patient> getAllPatients();
}
