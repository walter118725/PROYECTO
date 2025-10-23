package com.biblioteca.config;

import com.biblioteca.model.Rol;
import com.biblioteca.model.TipoRol;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.RolRepository;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RolRepository rolRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Crear roles si no existen
        if (rolRepository.count() == 0) {
            Rol rolAdmin = new Rol(TipoRol.ADMIN);
            Rol rolBibliotecario = new Rol(TipoRol.BIBLIOTECARIO);
            Rol rolUsuario = new Rol(TipoRol.USUARIO);
            
            rolRepository.save(rolAdmin);
            rolRepository.save(rolBibliotecario);
            rolRepository.save(rolUsuario);
            
            System.out.println("Roles creados exitosamente");
        }
        
        // Crear usuario administrador por defecto si no existe
        if (!usuarioRepository.existsByUsername("admin")) {
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setEmail("admin@biblioteca.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNombre("Administrador");
            admin.setApellido("Sistema");
            admin.setActivo(true);
            
            Set<Rol> rolesAdmin = new HashSet<>();
            rolesAdmin.add(rolRepository.findByNombre(TipoRol.ADMIN).get());
            admin.setRoles(rolesAdmin);
            
            usuarioRepository.save(admin);
            
            System.out.println("Usuario administrador creado:");
            System.out.println("Usuario: admin");
            System.out.println("Contraseña: admin123");
        }
        
        // Crear usuario bibliotecario de ejemplo
        if (!usuarioRepository.existsByUsername("bibliotecario")) {
            Usuario bibliotecario = new Usuario();
            bibliotecario.setUsername("bibliotecario");
            bibliotecario.setEmail("bibliotecario@biblioteca.com");
            bibliotecario.setPassword(passwordEncoder.encode("biblio123"));
            bibliotecario.setNombre("Juan");
            bibliotecario.setApellido("Bibliotecario");
            bibliotecario.setActivo(true);
            
            Set<Rol> rolesBibliotecario = new HashSet<>();
            rolesBibliotecario.add(rolRepository.findByNombre(TipoRol.BIBLIOTECARIO).get());
            bibliotecario.setRoles(rolesBibliotecario);
            
            usuarioRepository.save(bibliotecario);
            
            System.out.println("Usuario bibliotecario creado:");
            System.out.println("Usuario: bibliotecario");
            System.out.println("Contraseña: biblio123");
        }
    }
}