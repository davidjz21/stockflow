package com.stockflow.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stockflow.api.model.Cliente;


public interface ClienteRepo extends JpaRepository<Cliente, Long> {
    List<Cliente> findByEmail(String email);
}
