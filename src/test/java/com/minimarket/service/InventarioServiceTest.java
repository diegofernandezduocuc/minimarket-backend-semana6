package com.minimarket.service;

import com.minimarket.entity.Inventario;
import com.minimarket.repository.InventarioRepository;
import com.minimarket.service.impl.InventarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioServiceImpl inventarioService;

    @Test
    void registraEntradaDeInventario() {
        Inventario inventario = new Inventario();
        inventario.setCantidad(15);
        inventario.setTipoMovimiento("Entrada");
        inventario.setFechaMovimiento(new Date());

        when(inventarioRepository.save(inventario)).thenReturn(inventario);

        Inventario resultado = inventarioService.save(inventario);

        assertNotNull(resultado);
        assertEquals("Entrada", resultado.getTipoMovimiento());
        assertEquals(15, resultado.getCantidad());
        verify(inventarioRepository).save(inventario);
    }

    @Test
    void listaTodosLosMovimientos() {
        when(inventarioRepository.findAll()).thenReturn(List.of(new Inventario(), new Inventario()));

        List<Inventario> resultado = inventarioService.findAll();

        assertEquals(2, resultado.size());
        verify(inventarioRepository).findAll();
    }

    @Test
    void retornaMovimientoCuandoExiste() {
        Inventario inventario = new Inventario();
        inventario.setId(1L);
        inventario.setCantidad(7);
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventario));

        Inventario resultado = inventarioService.findById(1L);

        assertNotNull(resultado);
        assertEquals(7, resultado.getCantidad());
    }

    @Test
    void retornaNullCuandoMovimientoNoExiste() {
        when(inventarioRepository.findById(99L)).thenReturn(Optional.empty());

        Inventario resultado = inventarioService.findById(99L);

        assertNull(resultado);
    }

    @Test
    void eliminaMovimientoPorId() {
        inventarioService.deleteById(1L);

        verify(inventarioRepository).deleteById(1L);
    }

    @Test
    void consultaMovimientosPorProducto() {
        when(inventarioRepository.findByProductoId(10L)).thenReturn(List.of(new Inventario()));

        List<Inventario> resultado = inventarioService.findByProductoId(10L);

        assertEquals(1, resultado.size());
    }
}
