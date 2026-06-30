package com.minimarket.security.model;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomUserDetailsTest {

    @Test
    void entregaDatosDelUsuarioYNormalizaRoles() {
        Usuario usuario = new Usuario();
        usuario.setUsername("cajero");
        usuario.setPassword("clave123");
        usuario.setRoles(Set.of(
                new Rol("cajero"),
                new Rol(" ROLE_ADMIN "),
                new Rol(null),
                new Rol(" ")
        ));

        CustomUserDetails userDetails = new CustomUserDetails(usuario);

        Set<String> authorities = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        assertEquals("cajero", userDetails.getUsername());
        assertEquals("clave123", userDetails.getPassword());
        assertEquals(Set.of("ROLE_CAJERO", "ROLE_ADMIN", "ROLE_CLIENTE"), authorities);
        assertTrue(userDetails.isAccountNonExpired());
        assertTrue(userDetails.isAccountNonLocked());
        assertTrue(userDetails.isCredentialsNonExpired());
        assertTrue(userDetails.isEnabled());
    }
}
