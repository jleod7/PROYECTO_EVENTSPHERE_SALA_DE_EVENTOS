package com.eventsphere.web.consumo.service.impl;

import com.eventsphere.web.consumo.model.dto.request.ClienteRequestDTO;
import com.eventsphere.web.consumo.model.dto.response.ClienteResponseDTO;
import com.eventsphere.web.consumo.service.IClienteService;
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
public class ClienteServiceImpl implements IClienteService {

    private final WebClient webClient;

    public ClienteServiceImpl(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<ClienteResponseDTO> listar() {
        try {
            return webClient.get()
                    .uri("/clientes")
                    .retrieve()
                    .bodyToFlux(ClienteResponseDTO.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            Logger.getLogger(ClienteServiceImpl.class.getName()).log(Level.SEVERE, "Error al listar clientes: " + e.getMessage(), e);
            return Collections.emptyList();
        } catch (Exception e) {
            Logger.getLogger(ClienteServiceImpl.class.getName()).log(Level.SEVERE, "Error inesperado al listar clientes: " + e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    @Override
    public ClienteResponseDTO crear(@NonNull ClienteRequestDTO dto) {
        try {
            return webClient.post()
                    .uri("/clientes")
                    .bodyValue(dto)
                    .retrieve()
                    .bodyToMono(ClienteResponseDTO.class)
                    .block();
        } catch (WebClientResponseException e) {
            Logger.getLogger(ClienteServiceImpl.class.getName()).log(Level.SEVERE, "Error al crear cliente: " + e.getMessage(), e);
            return null;
        } catch (Exception e) {
            Logger.getLogger(ClienteServiceImpl.class.getName()).log(Level.SEVERE, "Error inesperado al crear cliente: " + e.getMessage(), e);
            return null;
        }
    }

    public Mono<ClienteResponseDTO> crearAsync(@NonNull ClienteRequestDTO dto) {
        return webClient.post()
                .uri("/clientes")
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(ClienteResponseDTO.class)
                .onErrorReturn(null);
    }

    public Mono<List<ClienteResponseDTO>> listarAsync() {
        return webClient.get()
                .uri("/clientes")
                .retrieve()
                .bodyToFlux(ClienteResponseDTO.class)
                .collectList()
                .onErrorReturn(Collections.emptyList());
    }
}