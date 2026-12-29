package com.stockflow.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.DetalleVenta;

public interface DetalleVentaRepo extends JpaRepository<DetalleVenta, Long> {

}
