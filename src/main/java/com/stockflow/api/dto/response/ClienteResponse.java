package com.stockflow.api.dto.response;

public class ClienteResponse {

    private Long id;
    private String nombre;
    private String email;
    private String celular;

    public ClienteResponse() {
    }

    public ClienteResponse(Long id, String nombre, String email, String celular) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.celular = celular;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

}
