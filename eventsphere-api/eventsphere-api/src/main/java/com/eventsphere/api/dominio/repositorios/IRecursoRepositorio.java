package com.eventsphere.api.dominio.repositorios;

import com.eventsphere.api.dominio.entidades.Recurso;
import java.util.List;
import java.util.Optional;

public interface IRecursoRepositorio {
    Recurso guardar(Recurso recurso);
    Optional<Recurso> buscarPorId(int id);
    List<Recurso> listarTodos();
    void eliminar(int id);
}