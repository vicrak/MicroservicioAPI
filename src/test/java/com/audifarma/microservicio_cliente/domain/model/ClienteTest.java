package com.audifarma.microservicio_cliente.domain.model;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void crearCliente_DebeCrearRecordCorrectamente() {
        List<Direccion> direcciones = new ArrayList<>();
        Cliente cliente = new Cliente(1L, "123", "CC", "Juan", "Perez", 30, true, direcciones);

        assertEquals(1L, cliente.id());
        assertEquals("123", cliente.numeroDocumento());
        assertEquals("CC", cliente.tipoDocumento());
        assertEquals("Juan", cliente.nombre());
        assertEquals("Perez", cliente.apellido());
        assertEquals(30, cliente.edad());
        assertEquals(true, cliente.activo());
    }
}