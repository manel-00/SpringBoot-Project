package com.medical_manager.demo.controller;

import com.medical_manager.demo.entity.FamilleActe;
import com.medical_manager.demo.service.FamilleActeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/familleActe")
public class FamilleActeController {

    private final FamilleActeService familleActeService;

    public FamilleActeController(FamilleActeService familleActeService) {
        this.familleActeService = familleActeService;
    }

    @PostMapping("/add")
    public FamilleActe ajouterFamilleActeEtActe(@RequestBody FamilleActe facte) {
        return familleActeService.ajouterFamilleActeEtActeAssocie(facte);
    }

    @PostMapping("/affecterActe")
    public void affecterActeAPathologie(@RequestParam String codeActe,
                                        @RequestParam String codePathologie) {
        familleActeService.affecterActeAPathologie(codeActe, codePathologie);
    }
}
