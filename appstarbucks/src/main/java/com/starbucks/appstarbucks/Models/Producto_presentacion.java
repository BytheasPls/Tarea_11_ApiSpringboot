package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "Producto_presentacion")

public class Producto_presentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto id_producto;

    @Column(length = 30, nullable = false)
    private String presentacion;

    @Column(nullable = false)
    private Float precio;

    @Column(nullable = false)
    private Integer stock;

    public Producto_presentacion() {
    }

    public Integer getIdProductoPresentacion() {
        return id;
    }

    public void setIdPorductoPresentacion(Integer id) {
        this.id = id;
    }

    public Producto getIdProducto() {
        return id_producto;
    }

    public void setIdProducto(Producto id_producto) {
        this.id_producto = id_producto;
    }

    public Float getPrecio() {
        return precio;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

}
