package com.stockflow.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.Venta;

public interface VentaRepo extends JpaRepository<Venta, Long> {

}
