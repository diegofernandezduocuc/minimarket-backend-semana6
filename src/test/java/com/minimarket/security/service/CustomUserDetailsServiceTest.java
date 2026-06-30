package com.minimarket.security.service;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.UsuarioRepository;
import com.minimarket.security.model.CustomUserDetails;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private CustomUserDetailsService customUserDetailsService;

    @Test
    void cargaUsuarioExistenteComoCustomUserDetails() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword("admin123");
        usuario.setRoles(Set.of(new Rol("ADMIN")));
        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));

        UserDetails resultado = customUserDetailsService.loadUserByUsername("admin");

        assertInstanceOf(CustomUserDetails.class, resultado);
        assertEquals("admin", resultado.getUsername());
        assertEquals("admin123", resultado.getPassword());
        assertEquals("ROLE_ADMIN", resultado.getAuthorities().iterator().next().getAuthority());
        verify(usuarioRepository).findByUsername("admin");
    }

    @Test
    void lanzaExcepcionCuandoUsuarioNoExiste() {
        when(usuarioRepository.findByUsername("desconocido")).thenReturn(Optional.empty());

        UsernameNotFoundException exception = assertThrows(
                UsernameNotFoundException.class,
                () -> customUserDetailsService.loadUserByUsername("desconocido")
        );

        assertEquals("Usuario no encontrado: desconocido", exception.getMessage());
        verify(usuarioRepository).findByUsername("desconocido");
    }
}
