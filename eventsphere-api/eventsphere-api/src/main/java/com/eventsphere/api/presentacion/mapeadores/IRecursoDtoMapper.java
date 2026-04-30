package com.eventsphere.api.presentacion.mapeadores;

import com.eventsphere.api.dominio.entidades.Recurso;
import com.eventsphere.api.presentacion.dto.request.RecursoRequestDTO;
import com.eventsphere.api.presentacion.dto.response.RecursoResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IRecursoDtoMapper {

    default Recurso toDomain(RecursoRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Recurso.crear(
                dto.getNombre(),
                dto.getTipo()
        );
    }

    default RecursoResponseDTO toResponseDto(Recurso recurso) {
        if (recurso == null) {
            return null;
        }

        RecursoResponseDTO dto = new RecursoResponseDTO();
        dto.setId(recurso.getId());
        dto.setNombre(recurso.getNombre());
        dto.setTipo(recurso.getTipo());
        dto.setDisponible(recurso.isDisponible());
        return dto;
    }
}