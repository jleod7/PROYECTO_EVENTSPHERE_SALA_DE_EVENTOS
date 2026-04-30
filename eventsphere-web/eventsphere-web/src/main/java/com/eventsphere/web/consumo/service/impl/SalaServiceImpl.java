package com.eventsphere.web.consumo.service.impl;

import com.eventsphere.web.consumo.model.dto.request.SalaRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.SalaResponseDTO;
import com.eventsphere.web.consumo.service.ISalaService;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Collections;
import java.util.logging.Logger;
import java.util.logging.Level;

@Service
public class SalaServiceImpl implements ISalaService {

    private final WebClient webClient;

    public SalaServiceImpl(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<SalaResponseDTO> listar() {
        try {
            return webClient.get()
                    .uri("/salas")
                    .retrieve()
                    .bodyToFlux(SalaResponseDTO.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error al listar salas: " + e.getMessage(), e);
            return Collections.emptyList();
        } catch (Exception e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error inesperado al listar salas: " + e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    @Override
    public List<SalaResponseDTO> listarActivas() {
        try {
            return webClient.get()
                    .uri("/salas/activas")
                    .retrieve()
                    .bodyToFlux(SalaResponseDTO.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error al listar salas activas: " + e.getMessage(), e);
            return Collections.emptyList();
        } catch (Exception e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error inesperado al listar salas activas: " + e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    @Override
    public SalaResponseDTO crear(@NonNull SalaRequestDTO dto) {
        try {
            return webClient.post()
                    .uri("/salas")
                    .bodyValue(dto)
                    .retrieve()
                    .bodyToMono(SalaResponseDTO.class)
                    .block();
        } catch (WebClientResponseException e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error al crear sala: " + e.getMessage(), e);
            return null;
        } catch (Exception e) {
            Logger.getLogger(SalaServiceImpl.class.getName()).log(Level.SEVERE, "Error inesperado al crear sala: " + e.getMessage(), e);
            return null;
        }
    }

    public Mono<SalaResponseDTO> crearAsync(@NonNull SalaRequestDTO dto) {
        return webClient.post()
                .uri("/salas")
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(SalaResponseDTO.class)
                .onErrorReturn(null);
    }

    public Mono<List<SalaResponseDTO>> listarAsync() {
        return webClient.get()
                .uri("/salas")
                .retrieve()
                .bodyToFlux(SalaResponseDTO.class)
                .collectList()
                .onErrorReturn(Collections.emptyList());
    }
}