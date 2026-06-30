package com.minimarket.service;

import com.minimarket.entity.Venta;
import com.minimarket.repository.VentaRepository;
import com.minimarket.service.impl.VentaServiceImpl;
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
class VentaServiceTest {

    @Mock
    private VentaRepository ventaRepository;

    @InjectMocks
    private VentaServiceImpl ventaService;

    @Test
    void generaVentaCorrectamente() {
        Venta venta = new Venta();
        venta.setFecha(new Date());

        when(ventaRepository.save(venta)).thenReturn(venta);

        Venta resultado = ventaService.save(venta);

        assertNotNull(resultado);
        assertNotNull(resultado.getFecha());
        verify(ventaRepository).save(venta);
    }

    @Test
    void listaTodasLasVentas() {
        when(ventaRepository.findAll()).thenReturn(List.of(new Venta()));

        List<Venta> resultado = ventaService.findAll();

        assertEquals(1, resultado.size());
        verify(ventaRepository).findAll();
    }

    @Test
    void retornaVentaCuandoExiste() {
        Venta venta = new Venta();
        venta.setId(1L);
        when(ventaRepository.findById(1L)).thenReturn(Optional.of(venta));

        Venta resultado = ventaService.findById(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void retornaNullCuandoVentaNoExiste() {
        when(ventaRepository.findById(99L)).thenReturn(Optional.empty());

        Venta resultado = ventaService.findById(99L);

        assertNull(resultado);
    }

    @Test
    void consultaVentasPorUsuario() {
        when(ventaRepository.findByUsuarioId(3L)).thenReturn(List.of(new Venta(), new Venta()));

        List<Venta> resultado = ventaService.findByUsuarioId(3L);

        assertEquals(2, resultado.size());
    }
}
