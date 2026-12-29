package com.stockflow.api.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.DetalleVentaRequest;
import com.stockflow.api.dto.response.DetalleVentaResponse;
import com.stockflow.api.model.DetalleVenta;
import com.stockflow.api.model.Producto;
import com.stockflow.api.model.Venta;
import com.stockflow.api.repository.DetalleVentaRepo;
import com.stockflow.api.repository.ProductoRepo;

import jakarta.transaction.Transactional;

@Service
public class DetalleVentaService {
    private final DetalleVentaRepo detalleVentaRepo;
    private final ProductoRepo productoRepo;

    public DetalleVentaService(DetalleVentaRepo detalleVentaRepo, ProductoRepo productoRepo) {
        this.detalleVentaRepo = detalleVentaRepo;
        this.productoRepo = productoRepo;
    }

    @Transactional
    public DetalleVentaResponse crear(Venta venta, DetalleVentaRequest request) {

        Producto producto = productoRepo.findById(request.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        BigDecimal subtotal = producto.getPrecio()
                .multiply((BigDecimal.valueOf(request.getCantidad())));

        DetalleVenta detalle = new DetalleVenta();

        detalle.setVenta(venta);
        detalle.setProducto(producto);
        detalle.setCantidad(request.getCantidad());
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(subtotal);

        DetalleVenta guardado = detalleVentaRepo.save(detalle);

        return new DetalleVentaResponse(
                guardado.getId(),
                guardado.getCantidad(),
                guardado.getPrecioUnitario(),
                guardado.getSubtotal(),
                venta.getId(),
                producto.getId(),
                producto.getNombre());

    }
}
