package com.muebleria.evaluacion_muebleria.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "muebles")
public class Mueble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String tipo;

    @Column(name = "precio_base")
    private Integer precioBase;

    private Integer stock;

    private String estado;

    private String tamano; // "Grande", "Mediano", "Pequeño"

    private String material;
    
    @OneToMany(mappedBy = "mueble", cascade = CascadeType.ALL)
    private List<Variante> variantes;

    public Mueble() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getPrecioBase() { return precioBase; }
    public void setPrecioBase(Integer precioBase) { this.precioBase = precioBase; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTamano() { return tamano; }
    public void setTamano(String tamano) { this.tamano = tamano; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
    
    public List<Variante> getVariantes() { return variantes; }
    public void setVariantes(List<Variante> variantes) { this.variantes = variantes; }
}