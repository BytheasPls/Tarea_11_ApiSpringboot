package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "Producto")
public class Producto {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria id_categoria;

    @Column(length = 30, nullable = false)
    private String nombre;

    @Column(length = 200, nullable = false)
    private String description;

    @Column(length = 30, nullable = false)
    private String estado;

    public Producto() {}

    public Integer getIdProducto() { return id; }
    public void setIdProducto(Integer id) { this.id = id; }

    public Categoria getCategoria() { return id_categoria; }
    public void setCategoria( Categoria id_categoria) { this.id_categoria = id_categoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
}
