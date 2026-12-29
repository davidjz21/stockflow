package com.stockflow.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.MovimientoInventario;


public interface MovimientoInventarioRepo extends JpaRepository<MovimientoInventario, Long> {

}
