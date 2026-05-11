package com.audifarma.microservicio_cliente.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.transaction.annotation.Transactional;

import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.audifarma.microservicio_cliente.domain.model.Direccion;

@DataJpaTest
class ClientePersistenceAdapterTest {

    @Autowired
    private ClienteJpaRepository clienteJpaRepository;

    @Test
    @Transactional
    void save_DebePersistirCliente() {
        ClientePersistenceAdapter adapter = new ClientePersistenceAdapter(clienteJpaRepository);
        
        Cliente cliente = new Cliente(
            null,
            "123",
            "CC",
            "Juan",
            "Perez",
            30,
            true,
            List.of(new Direccion(null, "Cundinamarca", "Bogota", "Calle 123"))
        );
        
        Cliente saved = adapter.save(cliente);
        
        assertEquals("123", saved.numeroDocumento());
        assertEquals(1, saved.direcciones().size());
    }

    @Test
    @Transactional
    void findAll_DebeRetornarTodos() {
        ClientePersistenceAdapter adapter = new ClientePersistenceAdapter(clienteJpaRepository);
        
        List<Cliente> result = adapter.findAll();
        
        assertTrue(result.isEmpty());
    }

    @Test
    @Transactional
    void findById_CuandoNoExiste_DebeRetornarVacio() {
        ClientePersistenceAdapter adapter = new ClientePersistenceAdapter(clienteJpaRepository);

        Optional<Cliente> result = adapter.findById(999L);
        
        assertTrue(result.isEmpty());
    }

    @Test
    @Transactional
    void findById_CuandoExiste_DebeRetornarCliente() {
        ClientePersistenceAdapter adapter = new ClientePersistenceAdapter(clienteJpaRepository);
        
        Cliente cliente = new Cliente(
            null,
            "456",
            "CC",
            "Maria",
            "Gomez",
            25,
            true,
            List.of()
        );
        Cliente saved = adapter.save(cliente);

        Optional<Cliente> result = adapter.findById(saved.id());
        
        assertTrue(result.isPresent());
        assertEquals("Maria", result.get().nombre());
    }

    @Test
    @Transactional
    void deleteById_DebeEliminarCliente() {
        ClientePersistenceAdapter adapter = new ClientePersistenceAdapter(clienteJpaRepository);
        
        Cliente cliente = new Cliente(
            null,
            "789",
            "CC",
            "Pedro",
            "Lopez",
            40,
            true,
            List.of()
        );
        adapter.save(cliente);

        adapter.deleteById(789L);

        Optional<Cliente> result = adapter.findById(789L);
        assertTrue(result.isEmpty());
    }
}