package com.audifarma.microservicio_cliente.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class DireccionTest {

    @Test
    void crearDireccion_DebeCrearRecordCorrectamente() {
        Direccion direccion = new Direccion(1L, "Cundinamarca", "Bogota", "Calle 123");

        assertEquals(1L, direccion.id());
        assertEquals("Cundinamarca", direccion.departamento());
        assertEquals("Bogota", direccion.ciudad());
        assertEquals("Calle 123", direccion.direccionCompleta());
    }
}