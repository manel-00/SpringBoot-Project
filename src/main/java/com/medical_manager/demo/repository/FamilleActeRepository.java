package com.medical_manager.demo.repository;

import com.medical_manager.demo.entity.FamilleActe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilleActeRepository extends JpaRepository<FamilleActe, Long> {
    FamilleActe findByCodeFA(String codeFA);
}
