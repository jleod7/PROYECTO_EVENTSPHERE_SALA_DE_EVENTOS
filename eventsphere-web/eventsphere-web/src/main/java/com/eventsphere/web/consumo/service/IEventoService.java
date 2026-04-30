package com.eventsphere.web.consumo.service;

import com.eventsphere.web.consumo.model.dto.request.EventoRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.EventoResponseDTO;
import java.util.List;

public interface IEventoService {
    List<EventoResponseDTO> listar();
    List<EventoResponseDTO> listarMesActual();
    EventoResponseDTO crear(EventoRequestDTO dto);
    void cancelar(int id);
    void eliminar(int id);
}