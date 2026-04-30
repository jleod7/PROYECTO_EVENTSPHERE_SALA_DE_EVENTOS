package com.eventsphere.api.presentacion.mapeadores;

import com.eventsphere.api.dominio.entidades.Cliente;
import com.eventsphere.api.presentacion.dto.request.ClienteRequestDTO;
import com.eventsphere.api.presentacion.dto.response.ClienteResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {

    default Cliente toDomain(ClienteRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Cliente.crear(
                dto.getNombre(),
                dto.getApellido(),
                dto.getEmail(),
                dto.getTelefono()
        );
    }

    default ClienteResponseDTO toResponseDto(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        return dto;
    }
}