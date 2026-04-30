package com.eventsphere.api.aplicacion.casouso.entrada;

import com.eventsphere.api.dominio.entidades.Sala;
import java.util.List;

public interface ISalaUseCase {
    Sala crear(Sala sala);
    Sala obtenerPorId(int id);
    List<Sala> listar();
    List<Sala> listarActivas();
    void eliminar(int id);
}