package com.stockflow.api.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.MovimientoInventarioRequest;
import com.stockflow.api.dto.response.MovimientoInventarioResponse;
import com.stockflow.api.enums.TipoMovimiento;
import com.stockflow.api.model.MovimientoInventario;
import com.stockflow.api.model.Producto;
import com.stockflow.api.repository.MovimientoInventarioRepo;
import com.stockflow.api.repository.ProductoRepo;

import jakarta.transaction.Transactional;

@Service
public class MovimientoInventarioService {

    private final MovimientoInventarioRepo movimientoInventarioRepo;
    private final ProductoRepo productoRepo;

    public MovimientoInventarioService(MovimientoInventarioRepo movimientoInventarioRepo, ProductoRepo productoRepo) {
        this.movimientoInventarioRepo = movimientoInventarioRepo;
        this.productoRepo = productoRepo;
    }

    @Transactional
    public MovimientoInventarioResponse crear(MovimientoInventarioRequest request) {
        Producto producto = productoRepo.findById(request.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (request.getTipo() == TipoMovimiento.ENTRADA) {
            producto.setStock(producto.getStock() + request.getCantidad());
        } else if (request.getTipo() == TipoMovimiento.SALIDA) {
            if (producto.getStock() < request.getCantidad()) {
                throw new RuntimeException("Stock insuficiente");
            }
            producto.setStock((producto.getStock() - request.getCantidad()));

        }
        productoRepo.save(producto);

        MovimientoInventario movimiento = new MovimientoInventario();

        movimiento.setTipo(request.getTipo());
        movimiento.setCantidad(request.getCantidad());
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setRazon(request.getRazon());
        movimiento.setProducto(producto);

        MovimientoInventario guardado = movimientoInventarioRepo.save(movimiento);

        return new MovimientoInventarioResponse(
                guardado.getId(),
                guardado.getTipo(),
                guardado.getCantidad(),
                guardado.getFecha(),
                guardado.getRazon(),
                producto.getId());
    }

}
