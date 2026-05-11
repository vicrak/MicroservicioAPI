package com.audifarma.microservicio_cliente.domain.model;

public record Direccion(
    Long id,
    String departamento,
    String ciudad,
    String direccionCompleta
) {}