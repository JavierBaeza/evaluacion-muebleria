package com.muebleria.evaluacion_muebleria.strategies;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.models.Variante;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PrecioNormalStrategy implements EstrategiaPrecio {

    @Override
    public Integer calcular(Mueble mueble, List<Variante> variantesSeleccionadas) {
        // Si es normal, solo retornamos el precio base del mueble
        return mueble.getPrecioBase();
    }
}