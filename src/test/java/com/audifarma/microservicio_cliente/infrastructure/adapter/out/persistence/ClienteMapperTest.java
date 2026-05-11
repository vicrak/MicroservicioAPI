package com.audifarma.microservicio_cliente.infrastructure.adapter.out.persistence;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.audifarma.microservicio_cliente.domain.model.Direccion;

class ClienteMapperTest {

    @Test
    void toDomainCliente_DebeConvertirEntityCorrectamente() {
        DireccionEntity dirEntity = new DireccionEntity();
        dirEntity.setId(1L);
        dirEntity.setDepartamento("Cundinamarca");
        dirEntity.setCiudad("Bogota");
        dirEntity.setDireccionCompleta("Calle 123");

        ClienteEntity entity = new ClienteEntity();
        entity.setId(1L);
        entity.setNumeroDocumento("123");
        entity.setTipoDocumento("CC");
        entity.setNombre("Juan");
        entity.setApellido("Perez");
        entity.setEdad(30);
        entity.setActivo(true);
        entity.setDirecciones(List.of(dirEntity));

        Cliente domain = ClienteMapper.toDomain(entity);

        assertEquals(1L, domain.id());
        assertEquals("123", domain.numeroDocumento());
        assertEquals("CC", domain.tipoDocumento());
        assertEquals("Juan", domain.nombre());
        assertEquals(1, domain.direcciones().size());
    }

    @Test
    void toDomainCliente_DebeRetornarNullCuandoEntityEsNull() {
        Cliente result = ClienteMapper.toDomain((ClienteEntity) null);
        assertNull(result);
    }

    @Test
    void toEntity_DebeConvertirDomainCorrectamente() {
        Direccion dir = new Direccion(1L, "Cundinamarca", "Bogota", "Calle 123");
        Cliente domain = new Cliente(1L, "123", "CC", "Juan", "Perez", 30, true, List.of(dir));

        ClienteEntity entity = ClienteMapper.toEntity(domain);

        assertEquals(1L, entity.getId());
        assertEquals("123", entity.getNumeroDocumento());
        assertEquals("CC", entity.getTipoDocumento());
        assertEquals("Juan", entity.getNombre());
        assertEquals(1, entity.getDirecciones().size());
    }
}