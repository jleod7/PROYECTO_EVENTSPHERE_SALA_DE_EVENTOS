package com.eventsphere.api.presentacion.controladores;

import com.eventsphere.api.aplicacion.casouso.entrada.IRecursoUseCase;
import com.eventsphere.api.presentacion.dto.request.RecursoRequestDTO;
import com.eventsphere.api.presentacion.dto.response.RecursoResponseDTO;
import com.eventsphere.api.presentacion.mapeadores.IRecursoDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recursos")
public class RecursoControlador {

    private final IRecursoUseCase useCase;
    private final IRecursoDtoMapper mapper;

    public RecursoControlador(IRecursoUseCase useCase, IRecursoDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecursoResponseDTO crear(@Valid @RequestBody RecursoRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<RecursoResponseDTO> listar() {
        return useCase.listar().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public RecursoResponseDTO obtener(@PathVariable int id) {
        return mapper.toResponseDto(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}