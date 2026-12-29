package com.stockflow.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.Categoria;


public interface CategoriaRepo extends JpaRepository<Categoria, Long> {
    Optional<Categoria> findByNombre(String nombre);
}
