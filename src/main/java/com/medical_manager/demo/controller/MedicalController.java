package com.medical_manager.demo.controller;

import com.medical_manager.demo.entity.Pathologie;
import com.medical_manager.demo.entity.Patient;
import com.medical_manager.demo.service.PathologieService;
import com.medical_manager.demo.service.PatientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MedicalController {

    private final PathologieService pathologieService;
    private final PatientService patientService;

    public MedicalController(PathologieService pathologieService, PatientService patientService) {
        this.pathologieService = pathologieService;
        this.patientService = patientService;
    }

    @PostMapping("/pathologies")
    public Pathologie ajouterPathologie(@RequestBody Pathologie path) {
        return pathologieService.ajouterPathologie(path);
    }

    @PostMapping("/patients/{codePath}")
    public Patient ajouterPatientEtAffecterAPathologie(
            @RequestBody Patient p,
            @PathVariable String codePath) {
        return patientService.ajouterPatientEtAffecterAPathologie(p, codePath);
    }
}
