package com.minimarket.controller;

import com.minimarket.entity.Inventario;
import com.minimarket.service.InventarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventarioControllerTest {

    @Mock
    private InventarioService inventarioService;

    @InjectMocks
    private InventarioController inventarioController;

    @Test
    void listarMovimientosRetornaMovimientosDelServicio() {
        List<Inventario> movimientos = List.of(crearInventario(1L));
        when(inventarioService.findAll()).thenReturn(movimientos);

        List<Inventario> resultado = inventarioController.listarMovimientosDeInventario();

        assertSame(movimientos, resultado);
        assertEquals(1, resultado.size());
        verify(inventarioService).findAll();
    }

    @Test
    void obtenerMovimientoExistenteRetornaOk() {
        Inventario inventario = crearInventario(1L);
        when(inventarioService.findById(1L)).thenReturn(inventario);

        ResponseEntity<Inventario> respuesta = inventarioController.obtenerMovimientoPorId(1L);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(inventario, respuesta.getBody());
    }

    @Test
    void obtenerMovimientoNoExistenteRetornaNotFound() {
        when(inventarioService.findById(99L)).thenReturn(null);

        ResponseEntity<Inventario> respuesta = inventarioController.obtenerMovimientoPorId(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
    }

    @Test
    void registrarMovimientoRetornaMovimientoGuardado() {
        Inventario inventario = crearInventario(null);
        Inventario guardado = crearInventario(2L);
        when(inventarioService.save(inventario)).thenReturn(guardado);

        Inventario resultado = inventarioController.registrarMovimiento(inventario);

        assertSame(guardado, resultado);
        verify(inventarioService).save(inventario);
    }

    @Test
    void actualizarMovimientoExistenteAsignaIdYRetornaOk() {
        Inventario existente = crearInventario(1L);
        Inventario cambios = crearInventario(null);
        cambios.setCantidad(8);
        when(inventarioService.findById(1L)).thenReturn(existente);
        when(inventarioService.save(cambios)).thenReturn(cambios);

        ResponseEntity<Inventario> respuesta = inventarioController.actualizarMovimiento(1L, cambios);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(1L, respuesta.getBody().getId());
        assertEquals(8, respuesta.getBody().getCantidad());
        verify(inventarioService).save(cambios);
    }

    @Test
    void actualizarMovimientoNoExistenteRetornaNotFound() {
        Inventario cambios = crearInventario(null);
        when(inventarioService.findById(99L)).thenReturn(null);

        ResponseEntity<Inventario> respuesta = inventarioController.actualizarMovimiento(99L, cambios);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(inventarioService, never()).save(cambios);
    }

    @Test
    void eliminarMovimientoExistenteRetornaNoContent() {
        Inventario inventario = crearInventario(1L);
        when(inventarioService.findById(1L)).thenReturn(inventario);

        ResponseEntity<Void> respuesta = inventarioController.eliminarMovimiento(1L);

        assertEquals(HttpStatus.NO_CONTENT, respuesta.getStatusCode());
        verify(inventarioService).deleteById(1L);
    }

    @Test
    void eliminarMovimientoNoExistenteRetornaNotFound() {
        when(inventarioService.findById(99L)).thenReturn(null);

        ResponseEntity<Void> respuesta = inventarioController.eliminarMovimiento(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(inventarioService, never()).deleteById(99L);
    }

    private Inventario crearInventario(Long id) {
        Inventario inventario = new Inventario();
        inventario.setId(id);
        inventario.setCantidad(5);
        inventario.setTipoMovimiento("Entrada");
        inventario.setFechaMovimiento(new Date());
        return inventario;
    }
}
