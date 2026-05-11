package com.audifarma.microservicio_cliente.application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.audifarma.microservicio_cliente.domain.port.ClienteRepositoryPort;

@Service
public class ClienteService {

    private final ClienteRepositoryPort clienteRepository;

    public ClienteService(ClienteRepositoryPort clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente crearCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> obtenerPorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Transactional
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        return clienteRepository.findById(id).map(cliente -> {
            Cliente clienteNuevo = new Cliente(
                cliente.id(),
                cliente.numeroDocumento(),
                clienteActualizado.tipoDocumento(),
                clienteActualizado.nombre(),
                clienteActualizado.apellido(),
                clienteActualizado.edad(),
                clienteActualizado.activo(),
                cliente.direcciones()
            );
            return clienteRepository.save(clienteNuevo);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}