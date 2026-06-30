package com.minimarket.config;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.RolRepository;
import com.minimarket.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initSecurityData(RolRepository rolRepository,
                                       UsuarioRepository usuarioRepository,
                                       PasswordEncoder passwordEncoder) {
        return args -> {
            Rol admin = crearRolSiNoExiste(rolRepository, "ADMIN");
            Rol cajero = crearRolSiNoExiste(rolRepository, "CAJERO");
            Rol cliente = crearRolSiNoExiste(rolRepository, "CLIENTE");

            crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "admin", "admin123", admin);
            crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "cajero", "cajero123", cajero);
            crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "cliente", "cliente123", cliente);
        };
    }

    private Rol crearRolSiNoExiste(RolRepository rolRepository, String nombre) {
        return rolRepository.findByNombre(nombre).orElseGet(() -> rolRepository.save(new Rol(nombre)));
    }

    private void crearUsuarioSiNoExiste(UsuarioRepository usuarioRepository,
                                        PasswordEncoder passwordEncoder,
                                        String username,
                                        String password,
                                        Rol rol) {
        if (usuarioRepository.findByUsername(username).isEmpty()) {
            Usuario usuario = new Usuario();
            usuario.setUsername(username);
            usuario.setPassword(passwordEncoder.encode(password));
            usuario.setRoles(Set.of(rol));
            usuarioRepository.save(usuario);
        }
    }
}
