package com.minimarket.service;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.UsuarioRepository;
import com.minimarket.service.impl.UsuarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @Test
    void buscaUsuarioPorUsernameValido() {
        Usuario usuario = new Usuario();
        usuario.setUsername("cajero");
        usuario.setPassword("cajero123");
        usuario.setRoles(Set.of(new Rol("CAJERO")));

        when(usuarioRepository.findByUsername("cajero")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findByUsername("cajero");

        assertTrue(resultado.isPresent());
        assertEquals("cajero", resultado.get().getUsername());
        assertEquals("CAJERO", resultado.get().getRoles().iterator().next().getNombre());
    }

    @Test
    void listaTodosLosUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(new Usuario(), new Usuario()));

        List<Usuario> resultado = usuarioService.findAll();

        assertEquals(2, resultado.size());
        verify(usuarioRepository).findAll();
    }

    @Test
    void buscaUsuarioPorIdValido() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("admin");
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("admin", resultado.get().getUsername());
    }

    @Test
    void buscaUsuarioPorUsernameInexistente() {
        when(usuarioRepository.findByUsername("sin_usuario")).thenReturn(Optional.empty());

        Optional<Usuario> resultado = usuarioService.findByUsername("sin_usuario");

        assertFalse(resultado.isPresent());
    }

    @Test
    void guardaUsuarioConRolCliente() {
        Usuario usuario = new Usuario();
        usuario.setUsername("cliente");
        usuario.setPassword("cliente123");
        usuario.setRoles(Set.of(new Rol("CLIENTE")));

        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        Usuario resultado = usuarioService.save(usuario);

        assertEquals("cliente", resultado.getUsername());
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void eliminaUsuarioPorId() {
        usuarioService.deleteById(1L);

        verify(usuarioRepository).deleteById(1L);
    }
}
