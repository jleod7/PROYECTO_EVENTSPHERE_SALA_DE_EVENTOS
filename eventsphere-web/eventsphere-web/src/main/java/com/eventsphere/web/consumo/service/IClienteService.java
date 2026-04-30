package com.eventsphere.web.consumo.service;

import com.eventsphere.web.consumo.model.dto.request.ClienteRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.ClienteResponseDTO;
import org.springframework.lang.NonNull;
import java.util.List;

public interface IClienteService {
    List<ClienteResponseDTO> listar();
    ClienteResponseDTO crear(@NonNull ClienteRequestDTO dto);
}