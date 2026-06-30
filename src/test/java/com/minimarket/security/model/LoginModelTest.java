package com.minimarket.security.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoginModelTest {

    @Test
    void loginRequestPermiteConstructoresYSetters() {
        LoginRequest request = new LoginRequest("admin", "admin123");

        assertEquals("admin", request.getUsername());
        assertEquals("admin123", request.getPassword());

        request.setUsername("cajero");
        request.setPassword("cajero123");

        assertEquals("cajero", request.getUsername());
        assertEquals("cajero123", request.getPassword());
    }

    @Test
    void loginResponsePermiteConstructoresYSetters() {
        LoginResponse response = new LoginResponse("Autenticacion exitosa", "admin");

        assertEquals("Autenticacion exitosa", response.getMensaje());
        assertEquals("admin", response.getUsername());

        response.setMensaje("Credenciales invalidas");
        response.setUsername("cliente");

        assertEquals("Credenciales invalidas", response.getMensaje());
        assertEquals("cliente", response.getUsername());
    }
}
