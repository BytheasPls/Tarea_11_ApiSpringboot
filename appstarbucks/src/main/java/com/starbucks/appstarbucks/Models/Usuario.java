package com.starbucks.appstarbucks.Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Usuario")

public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String Correo;

    @Column(length = 30, nullable = false)
    private String password;

    @Column(length = 30, nullable = false)
    private String nombres;

    @Column(length = 30, nullable = false)
    private String apellidos;

    @ManyToOne
    @JoinColumn(name = "id_documento")
    private Documento id_documento;

    @Column(length = 30, nullable = false)
    private String numero_documento;

    @Column(name = "cumpleaños")
    private LocalDate cumpleaños;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fecha_creacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fecha_actualizacion;

    public Usuario() { }

    public Integer getIdUsuario() { return id; }
    public void setIdUsuario( Integer id ) { this.id = id; }
    
    public String getCorreo() { return Correo; }
    public void setCorreo( String Correo ) { this.Correo = Correo; }

    public String getPassword() { return password; }
    public void setPassword( String password ) { this.password = password; }

    public String getNombres() { return nombres; }
    public void setNombres( String nombres ) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos( String apellidos ) { this.apellidos = apellidos; }

    public Documento getIdDocumento() { return id_documento; }
    public void setIdDocumento( Documento id_documento ) { this.id_documento = id_documento; }

    public LocalDate getCumpleaños() { return cumpleaños; }
    public void setCumpleaños( LocalDate cumpleaños ) { this.cumpleaños = cumpleaños; }

    public LocalDateTime getFechaActualizacion() { return fecha_actualizacion; }
    public void setFechaActualizacion(LocalDateTime fecha_actualizacion ) { this.fecha_actualizacion = fecha_actualizacion; }

    public LocalDateTime getFechaCreacion() { return fecha_creacion; }
    public void setFechaCreacion(LocalDateTime fecha_creacion ) { this.fecha_creacion = fecha_creacion; }
    
}
