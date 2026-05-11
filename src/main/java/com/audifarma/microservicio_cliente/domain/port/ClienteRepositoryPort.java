package com.audifarma.microservicio_cliente.domain.port;

import java.util.List;
import java.util.Optional;

import com.audifarma.microservicio_cliente.domain.model.Cliente;

public interface ClienteRepositoryPort {
    Cliente save(Cliente cliente);
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    void deleteById(Long id);
}