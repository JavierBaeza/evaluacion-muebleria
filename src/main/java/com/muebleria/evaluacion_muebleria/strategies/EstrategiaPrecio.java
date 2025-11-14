package com.muebleria.evaluacion_muebleria.strategies;

import com.muebleria.evaluacion_muebleria.models.Mueble;
import com.muebleria.evaluacion_muebleria.models.Variante;
import java.util.List;

public interface EstrategiaPrecio {
    Integer calcular(Mueble mueble, List<Variante> variantesSeleccionadas);
}