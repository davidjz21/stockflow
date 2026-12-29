package com.stockflow.api.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.DetalleVentaRequest;
import com.stockflow.api.dto.request.VentaRequest;
import com.stockflow.api.dto.response.DetalleVentaResponse;
import com.stockflow.api.dto.response.VentaResponse;
import com.stockflow.api.enums.EstadoVenta;
import com.stockflow.api.model.Cliente;
import com.stockflow.api.model.DetalleVenta;
import com.stockflow.api.model.Producto;
import com.stockflow.api.model.Venta;
import com.stockflow.api.repository.ClienteRepo;
import com.stockflow.api.repository.DetalleVentaRepo;
import com.stockflow.api.repository.ProductoRepo;
import com.stockflow.api.repository.VentaRepo;

import jakarta.transaction.Transactional;

@Service
public class VentaService {
    private final ProductoRepo productoRepo;
    private final VentaRepo ventaRepo;
    private final ClienteRepo clienteRepo;
    private final DetalleVentaRepo detalleVentaRepo;

    public VentaService(ProductoRepo productoRepo, VentaRepo ventaRepo, ClienteRepo clienteRepo,
            DetalleVentaRepo detalleVentaRepo) {
        this.productoRepo = productoRepo;
        this.ventaRepo = ventaRepo;
        this.clienteRepo = clienteRepo;
        this.detalleVentaRepo = detalleVentaRepo;
    }

    @Transactional
    public VentaResponse crear(VentaRequest request) {

        Cliente cliente = clienteRepo.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Venta venta = new Venta();
        venta.setCliente(cliente);
        venta.setFechaVenta(LocalDateTime.now());
        venta.setEstado(EstadoVenta.COMPLETADA);
        venta.setTotal(BigDecimal.ZERO);

        ventaRepo.save(venta);

        BigDecimal total = BigDecimal.ZERO;

        List<DetalleVentaResponse> detalles = new ArrayList<>();

        for (DetalleVentaRequest item : request.getDetalles()) {

            Producto producto = productoRepo.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente");
            }

            BigDecimal subtotal = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(item.getCantidad()));

            DetalleVenta detalle = new DetalleVenta();

            detalle.setVenta(venta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setSubtotal(subtotal);

            detalleVentaRepo.save(detalle);

            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepo.save(producto);

            total = total.add(subtotal);

            detalles.add(new DetalleVentaResponse(
                    detalle.getId(),
                    detalle.getCantidad(),
                    detalle.getPrecioUnitario(),
                    detalle.getSubtotal(),
                    venta.getId(),
                    producto.getId(),
                    producto.getNombre()));
        }

        venta.setTotal(total);
        ventaRepo.save(venta);

        return new VentaResponse(
                venta.getId(),
                venta.getFechaVenta(),
                venta.getTotal(),
                venta.getEstado(),
                cliente.getId(),
                cliente.getNombre(),
                detalles);

    }

}
