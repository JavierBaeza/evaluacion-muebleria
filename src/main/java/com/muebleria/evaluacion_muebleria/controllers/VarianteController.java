package com.muebleria.evaluacion_muebleria.controllers;

import com.muebleria.evaluacion_muebleria.models.Variante;
import com.muebleria.evaluacion_muebleria.repositories.VarianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/variantes")
public class VarianteController {
    @Autowired private VarianteRepository repo;
    
    @PostMapping
    public Variante crear(@RequestBody Variante v) {
        return repo.save(v);
    }
}