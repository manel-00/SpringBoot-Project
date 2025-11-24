package com.medical_manager.demo.repository;

import com.medical_manager.demo.entity.Acte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActeRepository extends JpaRepository<Acte, Long> {
    Acte findByCodeActe(String codeActe);
}
