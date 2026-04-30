package com.eventsphere.api.infraestructura.persistencia.mapeadores;

import com.eventsphere.api.dominio.entidades.Sala;
import com.eventsphere.api.infraestructura.persistencia.jpa.SalaJpa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ISalaJpaMapper {
    Sala toDomain(SalaJpa entity);
    SalaJpa toEntity(Sala sala);
}