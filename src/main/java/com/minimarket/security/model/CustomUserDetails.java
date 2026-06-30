package com.minimarket.security.model;

import com.minimarket.entity.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

    private final Usuario usuario;

    public CustomUserDetails(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return usuario.getRoles().stream()
                .map(rol -> normalizarRol(rol.getNombre()))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    private String normalizarRol(String nombreRol) {
        if (nombreRol == null || nombreRol.isBlank()) {
            return "ROLE_CLIENTE";
        }
        String rol = nombreRol.trim().toUpperCase();
        return rol.startsWith("ROLE_") ? rol : "ROLE_" + rol;
    }

    @Override
    public String getPassword() {
        return usuario.getPassword();
    }

    @Override
    public String getUsername() {
        return usuario.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
