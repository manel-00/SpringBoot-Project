package com.medical_manager.demo.repository;

import com.medical_manager.demo.entity.Pathologie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PathologieRepository extends JpaRepository<Pathologie, Long> {
    Pathologie findByCodePath(String codePath);
}
