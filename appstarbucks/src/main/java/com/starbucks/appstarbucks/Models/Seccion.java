package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "Seccion")
public class Seccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30, nullable = false)
    private String nombre;


    public Seccion() { }

    public Integer getIdSeccion() { return id; }
    public void setIdSeccion(Integer id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre ) { this.nombre = nombre; }
}
