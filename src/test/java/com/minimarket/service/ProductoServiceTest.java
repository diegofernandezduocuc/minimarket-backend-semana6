package com.minimarket.service;

import com.minimarket.entity.Producto;
import com.minimarket.repository.ProductoRepository;
import com.minimarket.service.impl.ProductoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    @Test
    void guardaProductoCorrectamente() {
        Producto producto = new Producto();
        producto.setNombre("Arroz");
        producto.setPrecio(1500.0);
        producto.setStock(30);

        when(productoRepository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.save(producto);

        assertNotNull(resultado);
        assertEquals("Arroz", resultado.getNombre());
        assertEquals(30, resultado.getStock());
        verify(productoRepository).save(producto);
    }

    @Test
    void listaTodosLosProductos() {
        when(productoRepository.findAll()).thenReturn(List.of(new Producto()));

        List<Producto> resultado = productoService.findAll();

        assertEquals(1, resultado.size());
        verify(productoRepository).findAll();
    }

    @Test
    void retornaProductoCuandoExiste() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Arroz");
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.findById(1L);

        assertNotNull(resultado);
        assertEquals("Arroz", resultado.getNombre());
    }

    @Test
    void retornaNullCuandoProductoNoExiste() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        Producto resultado = productoService.findById(99L);

        assertNull(resultado);
    }

    @Test
    void eliminaProductoPorId() {
        productoService.deleteById(1L);

        verify(productoRepository).deleteById(1L);
    }

    @Test
    void listaProductosPorCategoria() {
        when(productoRepository.findByCategoriaId(1L)).thenReturn(List.of(new Producto(), new Producto()));

        List<Producto> resultado = productoService.findByCategoriaId(1L);

        assertEquals(2, resultado.size());
    }
}
