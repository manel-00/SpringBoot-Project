package com.medical_manager.demo.service;

import com.medical_manager.demo.entity.Pathologie;

public interface PathologieService {
    Pathologie ajouterPathologie(Pathologie path);
    Pathologie getByCode(String code);
}
