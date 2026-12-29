package com.stockflow.api.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.Producto;

public interface ProductoRepo extends JpaRepository<Producto, Long> {
    Optional<Producto> findByNombre(String nombre);
}
