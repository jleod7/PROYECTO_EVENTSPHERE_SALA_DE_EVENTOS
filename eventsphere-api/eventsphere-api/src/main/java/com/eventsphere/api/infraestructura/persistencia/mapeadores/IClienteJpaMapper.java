package com.eventsphere.api.infraestructura.persistencia.mapeadores;

import com.eventsphere.api.dominio.entidades.Cliente;
import com.eventsphere.api.infraestructura.persistencia.jpa.ClienteJpa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {
    Cliente toDomain(ClienteJpa entity);
    ClienteJpa toEntity(Cliente cliente);
}