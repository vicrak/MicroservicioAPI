package com.audifarma.microservicio_cliente.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.stream.Collectors;

import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.audifarma.microservicio_cliente.domain.model.Direccion;

public class ClienteMapper {

    public static Cliente toDomain(ClienteEntity entity) {
        if (entity == null) return null;

        List<Direccion> direcciones = entity.getDirecciones().stream()
            .map(ClienteMapper::toDomain)
            .collect(Collectors.toList());

        return new Cliente(
            entity.getId(),
            entity.getNumeroDocumento(),
            entity.getTipoDocumento(),
            entity.getNombre(),
            entity.getApellido(),
            entity.getEdad(),
            entity.getActivo(),
            direcciones
        );
    }

    public static ClienteEntity toEntity(Cliente cliente) {
        if (cliente == null) return null;

        ClienteEntity entity = new ClienteEntity();
        entity.setId(cliente.id());
        entity.setNumeroDocumento(cliente.numeroDocumento());
        entity.setTipoDocumento(cliente.tipoDocumento());
        entity.setNombre(cliente.nombre());
        entity.setApellido(cliente.apellido());
        entity.setEdad(cliente.edad());
        entity.setActivo(cliente.activo());
        
        if (cliente.direcciones() != null) {
            entity.setDirecciones(cliente.direcciones().stream()
                .map(ClienteMapper::toEntity)
                .collect(Collectors.toList()));
        }
        
        return entity;
    }

    public static Direccion toDomain(DireccionEntity entity) {
        if (entity == null) return null;
        return new Direccion(
            entity.getId(),
            entity.getDepartamento(),
            entity.getCiudad(),
            entity.getDireccionCompleta()
        );
    }

    public static DireccionEntity toEntity(Direccion direccion) {
        if (direccion == null) return null;
        
        DireccionEntity entity = new DireccionEntity();
        entity.setId(direccion.id());
        entity.setDepartamento(direccion.departamento());
        entity.setCiudad(direccion.ciudad());
        entity.setDireccionCompleta(direccion.direccionCompleta());
        return entity;
    }
}