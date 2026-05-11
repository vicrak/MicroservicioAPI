package com.audifarma.microservicio_cliente.application.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.audifarma.microservicio_cliente.domain.port.ClienteRepositoryPort;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private Cliente cliente;

    @BeforeEach
    public void setUp() {
        cliente = new Cliente(
            1L,
            "1010",
            "CC",
            "Juan",
            "Perez",
            30,
            true,
            new ArrayList<>()
        );
    }

    @Test
    void crearCliente_DebeRetornarClienteGuardado() {
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        Cliente resultado = clienteService.crearCliente(cliente);

        assertNotNull(resultado);
        assertEquals("1010", resultado.numeroDocumento());
        verify(clienteRepository).save(any());
    }

    @Test
    void listarTodos_DebeRetornarListaDeClientes() {
        List<Cliente> clientes = List.of(cliente);
        when(clienteRepository.findAll()).thenReturn(clientes);

        List<Cliente> resultado = clienteService.listarTodos();

        assertEquals(1, resultado.size());
        verify(clienteRepository).findAll();
    }

    @Test
    void obtenerPorId_CuandoExiste_DebeRetornarCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Optional<Cliente> resultado = clienteService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Juan", resultado.get().nombre());
    }

    @Test
    void obtenerPorId_CuandoNoExiste_DebeRetornarVacio() {
        when(clienteRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Cliente> resultado = clienteService.obtenerPorId(999L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void actualizarCliente_CuandoExiste_DebeActualizarCliente() {
        Cliente clienteActualizado = new Cliente(
            1L,
            "1010",
            "TI",
            "Pedro",
            "Gomez",
            25,
            false,
            new ArrayList<>()
        );

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(i -> i.getArgument(0));

        Cliente resultado = clienteService.actualizarCliente(1L, clienteActualizado);

        assertEquals("Pedro", resultado.nombre());
        assertEquals("Gomez", resultado.apellido());
        assertEquals(25, resultado.edad());
        assertFalse(resultado.activo());
    }

    @Test
    void actualizarCliente_CuandoNoExiste_DebeLanzarExcepcion() {
        when(clienteRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> clienteService.actualizarCliente(999L, cliente));
    }

    @Test
    void eliminar_DebeLlamarRepositorio() {
        clienteService.eliminar(1L);

        verify(clienteRepository).deleteById(1L);
    }
}