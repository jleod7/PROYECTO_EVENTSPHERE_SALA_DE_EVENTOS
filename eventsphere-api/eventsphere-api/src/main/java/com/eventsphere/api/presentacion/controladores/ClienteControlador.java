package com.eventsphere.api.presentacion.controladores;

import com.eventsphere.api.aplicacion.casouso.entrada.IClienteUseCase;
import com.eventsphere.api.presentacion.dto.request.ClienteRequestDTO;
import com.eventsphere.api.presentacion.dto.response.ClienteResponseDTO;
import com.eventsphere.api.presentacion.mapeadores.IClienteDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    private final IClienteUseCase useCase;
    private final IClienteDtoMapper mapper;

    public ClienteControlador(IClienteUseCase useCase, IClienteDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
        return mapper.toResponseDto(useCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ClienteResponseDTO> listar() {
        return useCase.listar().stream()
                .map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public ClienteResponseDTO obtener(@PathVariable int id) {
        return mapper.toResponseDto(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        useCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}