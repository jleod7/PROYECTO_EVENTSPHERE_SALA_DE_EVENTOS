package com.eventsphere.api.dominio.repositorios;

import com.eventsphere.api.dominio.entidades.Evento;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IEventoRepositorio {
    Evento guardar(Evento evento);
    Optional<Evento> buscarPorId(int id);
    List<Evento> listarTodos();
    List<Evento> listarPorMesActual();
    List<Evento> listarPorSala(int salaId);
    List<Evento> listarPorFecha(LocalDate fecha);
    long contarEventosProgramadosPorFecha(LocalDate fecha);
    long contarEventosSolapadosEnHorario(LocalDateTime inicio, LocalDateTime fin);
    boolean existeConflictoEnSala(int salaId, LocalDateTime inicio, LocalDateTime fin);
    void eliminar(int id);
}