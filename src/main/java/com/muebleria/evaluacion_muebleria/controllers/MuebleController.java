package com.muebleria.evaluacion_muebleria.controllers;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.services.MuebleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/muebles")
public class MuebleController {

    private final MuebleService muebleService;

    @Autowired
    public MuebleController(MuebleService muebleService) {
        this.muebleService = muebleService;
    }

    @GetMapping
    public List<Mueble> listarMuebles() {
        return muebleService.listarMuebles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mueble> obtenerMueble(@PathVariable Long id) {
        return muebleService.obtenerPorId(id)
                .map(mueble -> ResponseEntity.ok(mueble))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mueble crearMueble(@RequestBody Mueble mueble) {
        return muebleService.guardarMueble(mueble);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mueble> actualizarMueble(@PathVariable Long id, @RequestBody Mueble muebleDetalles) {
        try {
            Mueble muebleActualizado = muebleService.actualizarMueble(id, muebleDetalles);
            return ResponseEntity.ok(muebleActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarMueble(@PathVariable Long id) {
        try {
            muebleService.desactivarMueble(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}