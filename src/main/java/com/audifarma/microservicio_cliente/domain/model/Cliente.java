package com.audifarma.microservicio_cliente.domain.model;

import java.util.List;

public record Cliente(
    Long id,
    String numeroDocumento,
    String tipoDocumento,
    String nombre,
    String apellido,
    Integer edad,
    Boolean activo,
    List<Direccion> direcciones
) {}