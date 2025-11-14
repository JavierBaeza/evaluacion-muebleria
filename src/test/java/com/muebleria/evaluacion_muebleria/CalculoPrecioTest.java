package com.muebleria.evaluacion_muebleria;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.models.Variante;
import com.muebleria.evaluacion_muebleria.strategies.PrecioConVariantesStrategy;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculoPrecioTest {

    // CASO 3: CALCULO DE PRECIO CON VARIANTES
    @Test
    void testCalculoPrecioConVariantes() {
        // 1. Preparar
        PrecioConVariantesStrategy estrategia = new PrecioConVariantesStrategy();

        Mueble mesa = new Mueble();
        mesa.setPrecioBase(50000);

        Variante barniz = new Variante();
        barniz.setPrecioAdicional(5000);

        Variante ruedas = new Variante();
        ruedas.setPrecioAdicional(2000);

        List<Variante> variantes = List.of(barniz, ruedas);

        // 2. Ejecutar
        Integer total = estrategia.calcular(mesa, variantes);

        // 3. Verificar (50.000 + 5.000 + 2.000 = 57.000)
        assertEquals(57000, total);
    }
}