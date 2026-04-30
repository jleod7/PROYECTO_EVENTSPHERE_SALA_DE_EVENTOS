package com.eventsphere.api.presentacion.controladores;

import com.eventsphere.api.aplicacion.casouso.entrada.ISalaUseCase;
import com.eventsphere.api.presentacion.dto.request.SalaRequestDTO;
import com.eventsphere.api.presentacion.dto.response.SalaResponseDTO;
import com.eventsphere.api.presentacion.mapeadores.ISalaDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaControlador {

    private final ISalaUseCase useCase;
    private final ISalaDtoMapper mapper;

    public SalaControlador(ISalaUseCase useCase, ISalaDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SalaResponseDTO crear(@Valid @RequestBody SalaRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<SalaResponseDTO> listar() {
        return useCase.listar().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/activas")
    public List<SalaResponseDTO> listarActivas() {
        return useCase.listarActivas().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public SalaResponseDTO obtener(@PathVariable int id) {
        return mapper.toResponseDto(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}