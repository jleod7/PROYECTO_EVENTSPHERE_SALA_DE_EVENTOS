package com.eventsphere.web.consumo.service.impl;

import com.eventsphere.web.consumo.model.dto.request.EventoRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.EventoResponseDTO;
import com.eventsphere.web.consumo.service.IEventoService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

@Service
public class EventoServiceImpl implements IEventoService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public EventoServiceImpl(WebClient webClient, ObjectMapper objectMapper) {
        this.webClient = webClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<EventoResponseDTO> listar() {
        return webClient.get()
                .uri("/eventos")
                .retrieve()
                .bodyToFlux(EventoResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public List<EventoResponseDTO> listarMesActual() {
        return webClient.get()
                .uri("/eventos/mes-actual")
                .retrieve()
                .bodyToFlux(EventoResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public EventoResponseDTO crear(EventoRequestDTO dto) {
        try {
            return webClient.post()
                    .uri("/eventos")
                    .bodyValue(dto)
                    .retrieve()
                    .bodyToMono(EventoResponseDTO.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException(extraerMensajeError(e));
        }
    }

    @Override
    public void cancelar(int id) {
        try {
            webClient.patch()
                    .uri("/eventos/" + id + "/cancelar")
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException(extraerMensajeError(e));
        }
    }

    @Override
    public void eliminar(int id) {
        try {
            webClient.delete()
                    .uri("/eventos/" + id)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException(extraerMensajeError(e));
        }
    }

    private String extraerMensajeError(WebClientResponseException e) {
        try {
            String body = e.getResponseBodyAsString();
            JsonNode json = objectMapper.readTree(body);

            if (json.has("message")) {
                return json.get("message").asText();
            }

            return "Error en la API: " + e.getStatusCode().value();
        } catch (Exception ex) {
            return "Error en la API: " + e.getMessage();
        }
    }
}