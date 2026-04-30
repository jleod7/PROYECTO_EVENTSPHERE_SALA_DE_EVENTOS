package com.eventsphere.api.infraestructura.persistencia.mapeadores;

import com.eventsphere.api.dominio.entidades.Recurso;
import com.eventsphere.api.infraestructura.persistencia.jpa.RecursoJpa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IRecursoJpaMapper {
    Recurso toDomain(RecursoJpa entity);
    RecursoJpa toEntity(Recurso recurso);
}