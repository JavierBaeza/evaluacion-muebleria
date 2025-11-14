package com.muebleria.evaluacion_muebleria.services;

import com.muebleria.evaluacion_muebleria.dtos.SolicitudVenta;
import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.models.Variante;
import com.muebleria.evaluacion_muebleria.repositories.MuebleRepository;
import com.muebleria.evaluacion_muebleria.repositories.VarianteRepository;
import com.muebleria.evaluacion_muebleria.strategies.PrecioConVariantesStrategy;
import com.muebleria.evaluacion_muebleria.strategies.PrecioNormalStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VentaService {

    @Autowired
    private MuebleRepository muebleRepository;
    
    @Autowired
    private VarianteRepository varianteRepository;

    // Inyectamos nuestro Patrón de diseño)
    @Autowired
    private PrecioNormalStrategy precioNormalStrategy;
    @Autowired
    private PrecioConVariantesStrategy precioConVariantesStrategy;

    // Método para solo calcular el total, no baja stock)
    public Integer cotizar(List<SolicitudVenta> solicitudes) {
        int totalVenta = 0;

        for (SolicitudVenta solicitud : solicitudes) {
            Mueble mueble = muebleRepository.findById(solicitud.getMuebleId())
                    .orElseThrow(() -> new RuntimeException("Mueble no encontrado"));

            List<Variante> variantes = varianteRepository.findAllById(solicitud.getVarianteIds());

            // Aquí decidimos qué estrategia usar en tiempo de ejecución
            Integer precioUnitario;
            if (variantes.isEmpty()) {
                precioUnitario = precioNormalStrategy.calcular(mueble, variantes);
            } else {
                precioUnitario = precioConVariantesStrategy.calcular(mueble, variantes);
            }

            totalVenta += precioUnitario * solicitud.getCantidad();
        }
        return totalVenta;
    }

    // Método para Confirmar la venta y baja stock)
    @Transactional // Importante: Si algo falla, deshace todos los cambios
    public Integer realizarVenta(List<SolicitudVenta> solicitudes) {
        int totalVenta = 0;

        for (SolicitudVenta solicitud : solicitudes) {
            Mueble mueble = muebleRepository.findById(solicitud.getMuebleId())
                    .orElseThrow(() -> new RuntimeException("Mueble no encontrado"));

            // 1. Verificar Stock (Requisito: mensaje de error específico)
            if (mueble.getStock() < solicitud.getCantidad()) {
                throw new RuntimeException("stock insuficiente");
            }

            // 2. Decrementar Stock
            mueble.setStock(mueble.getStock() - solicitud.getCantidad());
            muebleRepository.save(mueble); // Guardamos el nuevo stock

            // 3. Calcular precio para el total final
            List<Variante> variantes = varianteRepository.findAllById(solicitud.getVarianteIds());
            
            Integer precioUnitario;
            if (variantes.isEmpty()) {
                precioUnitario = precioNormalStrategy.calcular(mueble, variantes);
            } else {
                precioUnitario = precioConVariantesStrategy.calcular(mueble, variantes);
            }
            
            totalVenta += precioUnitario * solicitud.getCantidad();
        }
        
        return totalVenta; // Retornamos el monto total vendido
    }
}