package com.muebleria.evaluacion_muebleria.strategies;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.models.Variante;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PrecioConVariantesStrategy implements EstrategiaPrecio {

    @Override
    public Integer calcular(Mueble mueble, List<Variante> variantesSeleccionadas) {
        Integer total = mueble.getPrecioBase();
        
        if (variantesSeleccionadas != null) {
            for (Variante v : variantesSeleccionadas) {
                total += v.getPrecioAdicional();
            }
        }
        
        return total;
    }
}