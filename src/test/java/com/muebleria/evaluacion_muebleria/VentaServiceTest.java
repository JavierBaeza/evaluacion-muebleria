package com.muebleria.evaluacion_muebleria;

import com.muebleria.evaluacion_muebleria.dtos.SolicitudVenta;
import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.repositories.MuebleRepository;
import com.muebleria.evaluacion_muebleria.repositories.VarianteRepository;
import com.muebleria.evaluacion_muebleria.services.VentaService;
import com.muebleria.evaluacion_muebleria.strategies.PrecioConVariantesStrategy;
import com.muebleria.evaluacion_muebleria.strategies.PrecioNormalStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Usamos Mockito para no tocar la BD real
public class VentaServiceTest {

    @Mock
    private MuebleRepository muebleRepository;
    @Mock
    private VarianteRepository varianteRepository;
    @Mock
    private PrecioNormalStrategy precioNormalStrategy;
    @Mock
    private PrecioConVariantesStrategy precioConVariantesStrategy;

    @InjectMocks
    private VentaService ventaService; // El servicio que vamos a probar

    // CASO 1: VENTA EXITOSA (Debe bajar stock)
    @Test
    void testRealizarVentaExitosa() {
        // 1. Preparar datos (Arrange)
        Mueble mueble = new Mueble();
        mueble.setId(1L);
        mueble.setPrecioBase(1000);
        mueble.setStock(10); // Tenemos 10 en stock

        SolicitudVenta solicitud = new SolicitudVenta();
        solicitud.setMuebleId(1L);
        solicitud.setCantidad(2); // Queremos comprar 2
        solicitud.setVarianteIds(List.of()); // Sin variantes

        // Simulamos que el repositorio encuentra el mueble
        when(muebleRepository.findById(1L)).thenReturn(Optional.of(mueble));
        // Simulamos el cálculo de precio
        when(precioNormalStrategy.calcular(any(), any())).thenReturn(1000);

        // 2. Ejecutar acción (Act)
        ventaService.realizarVenta(List.of(solicitud));

        // 3. Verificar resultados (Assert)
        assertEquals(8, mueble.getStock()); // 10 - 2 = 8. ¡El stock debió bajar!
        verify(muebleRepository, times(1)).save(mueble); // Verificamos que se guardó en BD
    }

    // CASO 2: STOCK INSUFICIENTE (Debe fallar)
    @Test
    void testVentaStockInsuficiente() {
        // 1. Preparar datos
        Mueble mueble = new Mueble();
        mueble.setId(1L);
        mueble.setStock(1); // Solo queda 1

        SolicitudVenta solicitud = new SolicitudVenta();
        solicitud.setMuebleId(1L);
        solicitud.setCantidad(5); // Queremos 5 (Imposible)

        when(muebleRepository.findById(1L)).thenReturn(Optional.of(mueble));

        // 2. y 3. Ejecutar y Verificar Error
        Exception exception = assertThrows(RuntimeException.class, () -> {
            ventaService.realizarVenta(List.of(solicitud));
        });

        // Validamos que el mensaje sea EXACTAMENTE el que pide el PDF
        assertEquals("stock insuficiente", exception.getMessage());
    }
}