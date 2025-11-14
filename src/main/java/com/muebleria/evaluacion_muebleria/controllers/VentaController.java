package com.muebleria.evaluacion_muebleria.controllers;

import com.muebleria.evaluacion_muebleria.dtos.SolicitudVenta;
import com.muebleria.evaluacion_muebleria.services.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    // 1. Endpoint para solo COTIZAR (ver precio sin comprar)
    @PostMapping("/cotizar")
    public ResponseEntity<Map<String, Integer>> cotizar(@RequestBody List<SolicitudVenta> solicitudes) {
        Integer total = ventaService.cotizar(solicitudes);
        return ResponseEntity.ok(Map.of("total_cotizacion", total));
    }

    // 2. Endpoint para VENDER (baja stock)
    @PostMapping("/comprar")
    public ResponseEntity<?> comprar(@RequestBody List<SolicitudVenta> solicitudes) {
        try {
            Integer total = ventaService.realizarVenta(solicitudes);
            return ResponseEntity.ok(Map.of("mensaje", "Venta exitosa", "total_pagado", total));
        } catch (RuntimeException e) {
            // Aquí atrapamos el error de "stock insuficiente"
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}