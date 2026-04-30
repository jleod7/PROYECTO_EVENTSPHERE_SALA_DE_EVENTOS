package com.eventsphere.api.dominio.repositorios;

import com.eventsphere.api.dominio.entidades.Sala;
import java.util.List;
import java.util.Optional;

public interface ISalaRepositorio {
    Sala guardar(Sala sala);
    Optional<Sala> buscarPorId(int id);
    List<Sala> listarTodas();
    List<Sala> listarActivas();
    void eliminar(int id);
}