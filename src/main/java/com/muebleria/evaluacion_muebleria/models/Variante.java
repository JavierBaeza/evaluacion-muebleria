package com.muebleria.evaluacion_muebleria.models;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // Importante para evitar bucles infinitos al convertir a JSON

@Entity
@Table(name = "variantes")
public class Variante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "precio_adicional")
    private Integer precioAdicional; // Cuánto se suma al precio base

    @ManyToOne
    @JoinColumn(name = "mueble_id") // Crea la columna de llave foránea en la BD
    @JsonIgnore // Evita que al pedir una variante, te traiga el mueble, y ese mueble traiga las variantes infinitamente
    private Mueble mueble;

    public Variante() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getPrecioAdicional() { return precioAdicional; }
    public void setPrecioAdicional(Integer precioAdicional) { this.precioAdicional = precioAdicional; }

    public Mueble getMueble() { return mueble; }
    public void setMueble(Mueble mueble) { this.mueble = mueble; }
}