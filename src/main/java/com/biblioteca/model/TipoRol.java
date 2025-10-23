package com.biblioteca.model;

public enum TipoRol {
    ADMIN("Administrador"),
    BIBLIOTECARIO("Bibliotecario"),
    USUARIO("Usuario");
    
    private final String displayName;
    
    TipoRol(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}