package com.stockflow.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.ProductoRequest;
import com.stockflow.api.dto.response.ProductoResponse;
import com.stockflow.api.model.Categoria;
import com.stockflow.api.model.Producto;
import com.stockflow.api.repository.CategoriaRepo;
import com.stockflow.api.repository.ProductoRepo;

import jakarta.transaction.Transactional;

@Service
public class ProductoService {
    private final ProductoRepo productoRepo;
    private final CategoriaRepo categoriaRepo;

    public ProductoService(ProductoRepo productoRepo, CategoriaRepo categoriaRepo) {
        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        Categoria categoria = categoriaRepo.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        Producto producto = new Producto();

        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setDescripcion(request.getDescripcion());
        producto.setStockMinimo(request.getStockMinimo());
        producto.setCategoria(categoria);

        Producto guardado = productoRepo.save(producto);
        return convertirResponse(guardado);
    }

    public List<ProductoResponse> listar() {
        return productoRepo.findAll().stream()
                .map(this::convertirResponse)
                .toList();
    }

    public ProductoResponse obtenerPorId(Long id) {
        Producto producto = productoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return convertirResponse(producto);
    }

    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = productoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        Categoria categoria = categoriaRepo.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setDescripcion(request.getDescripcion());
        producto.setStockMinimo(request.getStockMinimo());
        producto.setCategoria(categoria);

        return convertirResponse(productoRepo.save(producto));
    }

    public void eliminar(Long id) {
        productoRepo.deleteById(id);
    }

    private ProductoResponse convertirResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getDescripcion(),
                producto.getStockMinimo(),
                producto.getCategoria().getId(),
                producto.getCategoria().getNombre());
    }
}
