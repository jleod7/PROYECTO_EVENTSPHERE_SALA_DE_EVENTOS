package com.eventsphere.api.aplicacion.casouso.entrada;

import com.eventsphere.api.dominio.entidades.Recurso;
import java.util.List;

public interface IRecursoUseCase {
    Recurso crear(Recurso recurso);
    Recurso obtenerPorId(int id);
    List<Recurso> listar();
    void eliminar(int id);
}