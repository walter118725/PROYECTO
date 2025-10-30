package com.biblioteca.service;

import com.biblioteca.model.Rol;
import com.biblioteca.model.TipoRol;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.RolRepository;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

// todo no es necesario para el parcial
@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Usuario guardarUsuario(Usuario usuario) {
        // Encriptar la contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        
        // Asignar rol por defecto
        if (usuario.getRoles().isEmpty()) {
            Set<Rol> roles = new HashSet<>();
            Rol rolUsuario = rolRepository.findByNombre(TipoRol.USUARIO)
                    .orElseThrow(() -> new RuntimeException("Rol USUARIO no encontrado"));
            roles.add(rolUsuario);
            usuario.setRoles(roles);
        }
        
        return usuarioRepository.save(usuario);
    }
    
    public boolean existeUsuario(String username) {
        return usuarioRepository.existsByUsername(username);
    }
    
    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }
    
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
}