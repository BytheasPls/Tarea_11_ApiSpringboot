package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

@Entity
@Table (name = "Categoria")

public class Categoria {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30, nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_seccion")
    private Seccion id_seccion;

    public Categoria() { }

    public Integer getIdCategoria() { return id; }
    public void setIdCategoria(Integer id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre ) { this.nombre = nombre; }

    public Seccion getSeccion() { return id_seccion; }
    public void setSeccion( Seccion id_seccion) { this.id_seccion = id_seccion; }

}
