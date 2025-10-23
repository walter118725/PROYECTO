package com.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(unique = true)
    private TipoRol nombre;
    
    // Constructores
    public Rol() {}
    
    public Rol(TipoRol nombre) {
        this.nombre = nombre;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public TipoRol getNombre() {
        return nombre;
    }
    
    public void setNombre(TipoRol nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return nombre.toString();
    }
}