package com.minimarket.controller;

import com.minimarket.entity.Producto;
import com.minimarket.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    @Test
    void listarProductosRetornaProductosDelServicio() {
        List<Producto> productos = List.of(crearProducto(1L, "Arroz"));
        when(productoService.findAll()).thenReturn(productos);

        List<Producto> resultado = productoController.listarProductos();

        assertSame(productos, resultado);
        assertEquals(1, resultado.size());
        verify(productoService).findAll();
    }

    @Test
    void obtenerProductoExistenteRetornaOk() {
        Producto producto = crearProducto(1L, "Arroz");
        when(productoService.findById(1L)).thenReturn(producto);

        ResponseEntity<Producto> respuesta = productoController.obtenerProductoPorId(1L);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(producto, respuesta.getBody());
    }

    @Test
    void obtenerProductoNoExistenteRetornaNotFound() {
        when(productoService.findById(99L)).thenReturn(null);

        ResponseEntity<Producto> respuesta = productoController.obtenerProductoPorId(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
    }

    @Test
    void guardarProductoRetornaProductoGuardado() {
        Producto producto = crearProducto(null, "Leche");
        Producto guardado = crearProducto(2L, "Leche");
        when(productoService.save(producto)).thenReturn(guardado);

        Producto resultado = productoController.guardarProducto(producto);

        assertSame(guardado, resultado);
        verify(productoService).save(producto);
    }

    @Test
    void actualizarProductoExistenteAsignaIdYRetornaOk() {
        Producto existente = crearProducto(1L, "Arroz");
        Producto cambios = crearProducto(null, "Arroz integral");
        when(productoService.findById(1L)).thenReturn(existente);
        when(productoService.save(cambios)).thenReturn(cambios);

        ResponseEntity<Producto> respuesta = productoController.actualizarProducto(1L, cambios);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(1L, respuesta.getBody().getId());
        assertSame(cambios, respuesta.getBody());
        verify(productoService).save(cambios);
    }

    @Test
    void actualizarProductoNoExistenteRetornaNotFound() {
        Producto cambios = crearProducto(null, "Arroz integral");
        when(productoService.findById(99L)).thenReturn(null);

        ResponseEntity<Producto> respuesta = productoController.actualizarProducto(99L, cambios);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(productoService, never()).save(cambios);
    }

    @Test
    void eliminarProductoExistenteRetornaNoContent() {
        Producto producto = crearProducto(1L, "Arroz");
        when(productoService.findById(1L)).thenReturn(producto);

        ResponseEntity<Void> respuesta = productoController.eliminarProducto(1L);

        assertEquals(HttpStatus.NO_CONTENT, respuesta.getStatusCode());
        verify(productoService).deleteById(1L);
    }

    @Test
    void eliminarProductoNoExistenteRetornaNotFound() {
        when(productoService.findById(99L)).thenReturn(null);

        ResponseEntity<Void> respuesta = productoController.eliminarProducto(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(productoService, never()).deleteById(99L);
    }

    private Producto crearProducto(Long id, String nombre) {
        Producto producto = new Producto();
        producto.setId(id);
        producto.setNombre(nombre);
        producto.setPrecio(1200.0);
        producto.setStock(10);
        return producto;
    }
}
