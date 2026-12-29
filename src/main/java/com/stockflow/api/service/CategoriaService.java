package com.stockflow.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.CategoriaRequest;
import com.stockflow.api.dto.response.CategoriaResponse;
import com.stockflow.api.model.Categoria;
import com.stockflow.api.repository.CategoriaRepo;

import jakarta.transaction.Transactional;

@Service
public class CategoriaService {

    private final CategoriaRepo categoriaRepo;

    public CategoriaService(CategoriaRepo categoriaRepo) {
        this.categoriaRepo = categoriaRepo;
    }

    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {

        Categoria categoria = new Categoria();

        categoria.setNombre(request.getNombre());
        categoria.setDescripcion(request.getDescripcion());

        Categoria guardado = categoriaRepo.save(categoria);
        return convertirResponse(guardado);
    }

    public List<CategoriaResponse> listar() {
        return categoriaRepo.findAll().stream()
                .map(this::convertirResponse)
                .toList();
    }

    public CategoriaResponse obtenerPorId(Long id) {
        Categoria categoria = categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return convertirResponse(categoria);
    }

    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        categoria.setNombre(request.getNombre());
        categoria.setDescripcion(request.getDescripcion());

        return convertirResponse(categoriaRepo.save(categoria));
    }

    public void eliminar(Long id) {
        categoriaRepo.deleteById(id);
    }

    private CategoriaResponse convertirResponse(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion());
    }
}
