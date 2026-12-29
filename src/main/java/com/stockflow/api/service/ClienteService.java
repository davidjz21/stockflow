package com.stockflow.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.stockflow.api.dto.request.ClienteRequest;
import com.stockflow.api.dto.response.ClienteResponse;
import com.stockflow.api.model.Cliente;
import com.stockflow.api.repository.ClienteRepo;

import jakarta.transaction.Transactional;

@Service
public class ClienteService {
    private final ClienteRepo clienteRepo;

    public ClienteService(ClienteRepo clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    @Transactional
    public ClienteResponse crear(ClienteRequest request) {
        Cliente cliente = new Cliente();

        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        cliente.setCelular(request.getCelular());

        Cliente guardado = clienteRepo.save(cliente);
        return convertirResponse(guardado);
    }

    public List<ClienteResponse> listar() {
        return clienteRepo.findAll().stream()
                .map(this::convertirResponse)
                .toList();
    }

    public ClienteResponse obtenerPorId(Long id) {
        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return convertirResponse(cliente);
    }

    public ClienteResponse actualizar(Long id, ClienteResponse request) {
        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        cliente.setCelular(request.getCelular());

        return convertirResponse(clienteRepo.save(cliente));
    }

    public void eliminar(Long id) {
        clienteRepo.deleteById(id);
    }

    private ClienteResponse convertirResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getEmail(),
                cliente.getCelular());
    }
}
