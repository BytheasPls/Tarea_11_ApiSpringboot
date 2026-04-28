package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

@Entity
@Table (name = "Documento")

public class Documento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30, nullable = false)
    private String tipo;


    public Documento() { }

    public Integer getIdDocumento() { return id; }
    public void setIdDocumento(Integer id) { this.id = id; }
    
    public String getNombre() { return tipo; }
    public void setNombre(String tipo ) { this.tipo = tipo; }
}
