package com.medical_manager.demo.service;

import com.medical_manager.demo.entity.FamilleActe;

public interface FamilleActeService {
    FamilleActe ajouterFamilleActeEtActeAssocie(FamilleActe facte);
    void affecterActeAPathologie(String codeActe, String codePathologie);
}
