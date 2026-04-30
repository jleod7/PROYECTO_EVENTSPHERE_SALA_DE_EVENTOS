package com.eventsphere.api.presentacion.mapeadores;

import com.eventsphere.api.dominio.entidades.Sala;
import com.eventsphere.api.presentacion.dto.request.SalaRequestDTO;
import com.eventsphere.api.presentacion.dto.response.SalaResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ISalaDtoMapper {

    default Sala toDomain(SalaRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Sala.crear(
                dto.getNombre(),
                dto.getCapacidad(),
                dto.getDescripcion()
        );
    }

    default SalaResponseDTO toResponseDto(Sala sala) {
        if (sala == null) {
            return null;
        }

        SalaResponseDTO dto = new SalaResponseDTO();
        dto.setId(sala.getId());
        dto.setNombre(sala.getNombre());
        dto.setCapacidad(sala.getCapacidad());
        dto.setDescripcion(sala.getDescripcion());
        dto.setActiva(sala.isActiva());
        return dto;
    }
}