package com.eventsphere.web.consumo.service;

import com.eventsphere.web.consumo.model.dto.request.SalaRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.SalaResponseDTO;
import org.springframework.lang.NonNull;
import java.util.List;

public interface ISalaService {
    List<SalaResponseDTO> listarActivas();
    List<SalaResponseDTO> listar();
    SalaResponseDTO crear(@NonNull SalaRequestDTO dto);
}