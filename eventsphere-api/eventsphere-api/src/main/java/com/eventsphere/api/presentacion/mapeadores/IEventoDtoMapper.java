package com.eventsphere.api.presentacion.mapeadores;

import com.eventsphere.api.dominio.entidades.Evento;
import com.eventsphere.api.presentacion.dto.request.EventoRequestDTO;
import com.eventsphere.api.presentacion.dto.response.EventoResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IEventoDtoMapper {

    default Evento toDomain(EventoRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Evento.crear(
                dto.getNombre(),
                dto.getFechaInicio(),
                dto.getFechaFin(),
                dto.getAsistentesEstimados(),
                dto.getSalaId(),
                dto.getClienteId()
        );
    }

    default EventoResponseDTO toResponseDto(Evento evento) {
        if (evento == null) {
            return null;
        }

        EventoResponseDTO dto = new EventoResponseDTO();
        dto.setId(evento.getId());
        dto.setNombre(evento.getNombre());
        dto.setFechaInicio(evento.getFechaInicio());
        dto.setFechaFin(evento.getFechaFin());
        dto.setAsistentesEstimados(evento.getAsistentesEstimados());
        dto.setEstado(evento.getEstado());
        dto.setSalaId(evento.getSalaId());
        dto.setClienteId(evento.getClienteId());
        return dto;
    }
}