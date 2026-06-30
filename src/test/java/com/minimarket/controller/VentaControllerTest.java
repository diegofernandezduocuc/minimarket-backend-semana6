package com.minimarket.controller;

import com.minimarket.entity.Venta;
import com.minimarket.service.VentaService;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VentaControllerTest {

    @Mock
    private VentaService ventaService;

    @InjectMocks
    private VentaController ventaController;

    @Test
    void listarVentasRetornaVentasDelServicio() {
        List<Venta> ventas = List.of(crearVenta(1L));
        when(ventaService.findAll()).thenReturn(ventas);

        List<Venta> resultado = ventaController.listarVentas();

        assertSame(ventas, resultado);
        assertEquals(1, resultado.size());
        verify(ventaService).findAll();
    }

    @Test
    void obtenerVentaExistenteRetornaOk() {
        Venta venta = crearVenta(1L);
        when(ventaService.findById(1L)).thenReturn(venta);

        ResponseEntity<Venta> respuesta = ventaController.obtenerVentaPorId(1L);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(venta, respuesta.getBody());
    }

    @Test
    void obtenerVentaNoExistenteRetornaNotFound() {
        when(ventaService.findById(99L)).thenReturn(null);

        ResponseEntity<Venta> respuesta = ventaController.obtenerVentaPorId(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
    }

    @Test
    void guardarVentaRetornaVentaGuardada() {
        Venta venta = crearVenta(null);
        Venta guardada = crearVenta(2L);
        when(ventaService.save(venta)).thenReturn(guardada);

        Venta resultado = ventaController.guardarVenta(venta);

        assertSame(guardada, resultado);
        verify(ventaService).save(venta);
    }

    private Venta crearVenta(Long id) {
        Venta venta = new Venta();
        venta.setId(id);
        venta.setFecha(new Date());
        return venta;
    }
}
