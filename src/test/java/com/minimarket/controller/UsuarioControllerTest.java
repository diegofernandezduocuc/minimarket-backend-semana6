package com.minimarket.controller;

import com.minimarket.entity.Usuario;
import com.minimarket.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private UsuarioController usuarioController;

    @Test
    void listarUsuariosRetornaUsuariosDelServicio() {
        List<Usuario> usuarios = List.of(crearUsuario(1L, "admin"));
        when(usuarioService.findAll()).thenReturn(usuarios);

        List<Usuario> resultado = usuarioController.listarUsuarios();

        assertSame(usuarios, resultado);
        assertEquals(1, resultado.size());
        verify(usuarioService).findAll();
    }

    @Test
    void obtenerUsuarioExistenteRetornaOk() {
        Usuario usuario = crearUsuario(1L, "admin");
        when(usuarioService.findById(1L)).thenReturn(Optional.of(usuario));

        ResponseEntity<Usuario> respuesta = usuarioController.obtenerUsuarioPorId(1L);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(usuario, respuesta.getBody());
    }

    @Test
    void obtenerUsuarioNoExistenteRetornaNotFound() {
        when(usuarioService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Usuario> respuesta = usuarioController.obtenerUsuarioPorId(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
    }

    @Test
    void guardarUsuarioRetornaUsuarioGuardado() {
        Usuario usuario = crearUsuario(null, "cliente");
        Usuario guardado = crearUsuario(2L, "cliente");
        when(usuarioService.save(usuario)).thenReturn(guardado);

        Usuario resultado = usuarioController.guardarUsuario(usuario);

        assertSame(guardado, resultado);
        verify(usuarioService).save(usuario);
    }

    @Test
    void actualizarUsuarioExistenteAsignaIdYRetornaOk() {
        Usuario existente = crearUsuario(1L, "admin");
        Usuario cambios = crearUsuario(null, "admin2");
        when(usuarioService.findById(1L)).thenReturn(Optional.of(existente));
        when(usuarioService.save(cambios)).thenReturn(cambios);

        ResponseEntity<Usuario> respuesta = usuarioController.actualizarUsuario(1L, cambios);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(1L, respuesta.getBody().getId());
        assertEquals("admin2", respuesta.getBody().getUsername());
        verify(usuarioService).save(cambios);
    }

    @Test
    void actualizarUsuarioNoExistenteRetornaNotFound() {
        Usuario cambios = crearUsuario(null, "admin2");
        when(usuarioService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Usuario> respuesta = usuarioController.actualizarUsuario(99L, cambios);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(usuarioService, never()).save(cambios);
    }

    @Test
    void eliminarUsuarioExistenteRetornaNoContent() {
        Usuario usuario = crearUsuario(1L, "admin");
        when(usuarioService.findById(1L)).thenReturn(Optional.of(usuario));

        ResponseEntity<Void> respuesta = usuarioController.eliminarUsuario(1L);

        assertEquals(HttpStatus.NO_CONTENT, respuesta.getStatusCode());
        verify(usuarioService).deleteById(1L);
    }

    @Test
    void eliminarUsuarioNoExistenteRetornaNotFound() {
        when(usuarioService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Void> respuesta = usuarioController.eliminarUsuario(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(usuarioService, never()).deleteById(99L);
    }

    private Usuario crearUsuario(Long id, String username) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setUsername(username);
        usuario.setPassword("password123");
        return usuario;
    }
}
