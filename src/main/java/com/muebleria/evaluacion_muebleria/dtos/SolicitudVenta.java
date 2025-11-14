package com.muebleria.evaluacion_muebleria.dtos;

import java.util.List;

public class SolicitudVenta {
    private Long muebleId;
    private List<Long> varianteIds;
    private Integer cantidad;

    public Long getMuebleId() { return muebleId; }
    public void setMuebleId(Long muebleId) { this.muebleId = muebleId; }

    public List<Long> getVarianteIds() { return varianteIds; }
    public void setVarianteIds(List<Long> varianteIds) { this.varianteIds = varianteIds; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}