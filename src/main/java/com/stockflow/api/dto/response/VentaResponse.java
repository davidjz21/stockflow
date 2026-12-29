package com.stockflow.api.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.stockflow.api.enums.EstadoVenta;

public class VentaResponse {
    private Long id;
    private LocalDateTime fechaVenta;
    private BigDecimal total;
    private EstadoVenta estado;
    private Long clienteId;
    private String nombreCliente;
    private List<DetalleVentaResponse> detalles;

    public VentaResponse() {
    }

    public VentaResponse(Long id, LocalDateTime fechaVenta, BigDecimal total, EstadoVenta estado, Long clienteId,
            String nombreCliente, List<DetalleVentaResponse> detalles) {
        this.id = id;
        this.fechaVenta = fechaVenta;
        this.total = total;
        this.estado = estado;
        this.clienteId = clienteId;
        this.nombreCliente = nombreCliente;
        this.detalles = detalles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public EstadoVenta getEstado() {
        return estado;
    }

    public void setEstado(EstadoVenta estado) {
        this.estado = estado;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public List<DetalleVentaResponse> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleVentaResponse> detalles) {
        this.detalles = detalles;
    }

}
