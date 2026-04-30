package com.eventsphere.api.aplicacion.casouso.impl;

import com.eventsphere.api.aplicacion.casouso.entrada.IEventoUseCase;
import com.eventsphere.api.dominio.entidades.Evento;
import com.eventsphere.api.dominio.entidades.Sala;
import com.eventsphere.api.dominio.repositorios.IEventoRepositorio;
import com.eventsphere.api.dominio.repositorios.ISalaRepositorio;
import java.util.List;

public class EventoUseCaseImpl implements IEventoUseCase {

    private static final int MAX_EVENTOS_POR_DIA = 6;
    private static final int MAX_EVENTOS_SIMULTANEOS = 3;

    private final IEventoRepositorio eventoRepositorio;
    private final ISalaRepositorio salaRepositorio;

    public EventoUseCaseImpl(IEventoRepositorio eventoRepositorio,
                             ISalaRepositorio salaRepositorio) {
        this.eventoRepositorio = eventoRepositorio;
        this.salaRepositorio = salaRepositorio;
    }

    @Override
    public Evento crear(Evento evento) {
        Sala sala = salaRepositorio.buscarPorId(evento.getSalaId())
                .orElseThrow(() -> new IllegalArgumentException("La sala seleccionada no existe."));

        if (evento.getAsistentesEstimados() > sala.getCapacidad()) {
            throw new IllegalArgumentException(
                    "La sala seleccionada no tiene capacidad suficiente para la cantidad de asistentes ingresada."
            );
        }

        long eventosDia = eventoRepositorio
                .contarEventosProgramadosPorFecha(evento.getFechaInicio().toLocalDate());

        if (eventosDia >= MAX_EVENTOS_POR_DIA) {
            throw new IllegalArgumentException(
                    "No se puede registrar el evento porque ya se alcanzó el máximo de 6 eventos permitidos para ese día."
            );
        }

        long eventosSolapados = eventoRepositorio
                .contarEventosSolapadosEnHorario(evento.getFechaInicio(), evento.getFechaFin());

        if (eventosSolapados >= MAX_EVENTOS_SIMULTANEOS) {
            throw new IllegalArgumentException(
                    "No se puede registrar el evento porque ya existen 3 eventos simultáneos en ese rango de tiempo."
            );
        }

        boolean hayConflicto = eventoRepositorio.existeConflictoEnSala(
                evento.getSalaId(),
                evento.getFechaInicio(),
                evento.getFechaFin()
        );

        if (hayConflicto) {
            throw new IllegalArgumentException(
                    "No se puede registrar el evento porque la sala seleccionada ya está ocupada en ese horario."
            );
        }

        return eventoRepositorio.guardar(evento);
    }

    @Override
    public Evento obtenerPorId(int id) {
        return eventoRepositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
    }

    @Override
    public List<Evento> listar() {
        return eventoRepositorio.listarTodos();
    }

    @Override
    public List<Evento> listarMesActual() {
        return eventoRepositorio.listarPorMesActual();
    }

    @Override
    public List<Evento> listarPorSala(int salaId) {
        return eventoRepositorio.listarPorSala(salaId);
    }

    @Override
    public Evento cancelar(int id) {
        Evento evento = obtenerPorId(id);
        Evento cancelado = evento.cancelar();
        return eventoRepositorio.guardar(cancelado);
    }

    @Override
    public void eliminar(int id) {
        eventoRepositorio.eliminar(id);
    }
}