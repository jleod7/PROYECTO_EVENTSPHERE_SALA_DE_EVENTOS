package com.eventsphere.api.presentacion.controladores;

import com.eventsphere.api.aplicacion.casouso.entrada.IEventoUseCase;
import com.eventsphere.api.presentacion.dto.request.EventoRequestDTO;
import com.eventsphere.api.presentacion.dto.response.EventoResponseDTO;
import com.eventsphere.api.presentacion.mapeadores.IEventoDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoControlador {

    private final IEventoUseCase useCase;
    private final IEventoDtoMapper mapper;

    public EventoControlador(IEventoUseCase useCase, IEventoDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoResponseDTO crear(@Valid @RequestBody EventoRequestDTO request) {
        return mapper.toResponseDto(
                useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<EventoResponseDTO> listar() {
        return useCase.listar().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/mes-actual")
    public List<EventoResponseDTO> listarMesActual() {
        return useCase.listarMesActual().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/sala/{salaId}")
    public List<EventoResponseDTO> listarPorSala(@PathVariable int salaId) {
        return useCase.listarPorSala(salaId).stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public EventoResponseDTO obtener(@PathVariable int id) {
        return mapper.toResponseDto(useCase.obtenerPorId(id));
    }

    @PatchMapping("/{id}/cancelar")
    public EventoResponseDTO cancelar(@PathVariable int id) {
        return mapper.toResponseDto(useCase.cancelar(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}