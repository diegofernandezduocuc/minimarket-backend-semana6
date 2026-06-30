package com.minimarket.security.model;

public class LoginResponse {
    private String mensaje;
    private String username;

    public LoginResponse() {
    }

    public LoginResponse(String mensaje, String username) {
        this.mensaje = mensaje;
        this.username = username;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
