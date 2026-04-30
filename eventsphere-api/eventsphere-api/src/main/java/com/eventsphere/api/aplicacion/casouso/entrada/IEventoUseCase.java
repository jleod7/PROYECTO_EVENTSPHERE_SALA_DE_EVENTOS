package com.eventsphere.api.aplicacion.casouso.entrada;

import com.eventsphere.api.dominio.entidades.Evento;
import java.util.List;

public interface IEventoUseCase {
    Evento crear(Evento evento);
    Evento obtenerPorId(int id);
    List<Evento> listar();
    List<Evento> listarMesActual();
    List<Evento> listarPorSala(int salaId);
    Evento cancelar(int id);
    void eliminar(int id);
}