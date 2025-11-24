package com.medical_manager.demo.service.impl;

import com.medical_manager.demo.entity.Pathologie;
import com.medical_manager.demo.repository.PathologieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medical_manager.demo.service.PathologieService;

@Service
@RequiredArgsConstructor
public class PathologieServiceImpl implements PathologieService {

    @Autowired
    private PathologieRepository repo;

    @Override
    public Pathologie ajouterPathologie(Pathologie path) {
        path.setArchive(false); // default non archivé
        return repo.save(path);
    }

    @Override
    public Pathologie getByCode(String code) {
        return repo.findByCodePath(code);
    }
}
