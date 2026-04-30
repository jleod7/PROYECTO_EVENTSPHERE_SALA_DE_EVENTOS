package com.eventsphere.api.infraestructura.persistencia.adaptadores;

import com.eventsphere.api.dominio.entidades.Evento;
import com.eventsphere.api.dominio.repositorios.IEventoRepositorio;
import com.eventsphere.api.infraestructura.persistencia.mapeadores.IEventoJpaMapper;
import com.eventsphere.api.infraestructura.repositorios.IEventoJpaRepositorio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EventoRepositorioImpl implements IEventoRepositorio {

    private final IEventoJpaRepositorio jpaRepositorio;
    private final IEventoJpaMapper mapper;

    public EventoRepositorioImpl(IEventoJpaRepositorio jpaRepositorio,
                                  IEventoJpaMapper mapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.mapper = mapper;
    }

    @Override
    public Evento guardar(Evento evento) {
        var entity = mapper.toEntity(evento);
        var guardado = jpaRepositorio.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    public Optional<Evento> buscarPorId(int id) {
        return jpaRepositorio.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Evento> listarTodos() {
        return jpaRepositorio.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Evento> listarPorMesActual() {
        LocalDate hoy = LocalDate.now();
        LocalDateTime inicioMes = hoy.withDayOfMonth(1).atStartOfDay();
        LocalDateTime finMes = hoy.withDayOfMonth(1).plusMonths(1).atStartOfDay();

        return jpaRepositorio.findEventosMesActual(inicioMes, finMes)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Evento> listarPorSala(int salaId) {
        return jpaRepositorio.findBySalaId(salaId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Evento> listarPorFecha(LocalDate fecha) {
        return jpaRepositorio.findAll()
                .stream()
                .filter(e -> e.getFechaInicio() != null
                        && e.getFechaInicio().toLocalDate().equals(fecha))
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public long contarEventosProgramadosPorFecha(LocalDate fecha) {
        LocalDateTime inicio = fecha.atStartOfDay();
        LocalDateTime fin = fecha.plusDays(1).atStartOfDay();
        return jpaRepositorio.countEventosProgramadosPorFecha(inicio, fin);
    }

    @Override
    public long contarEventosSolapadosEnHorario(LocalDateTime inicio,
                                                 LocalDateTime fin) {
        return jpaRepositorio.countEventosSolapados(inicio, fin);
    }

    @Override
    public boolean existeConflictoEnSala(int salaId,
                                          LocalDateTime inicio,
                                          LocalDateTime fin) {
        return jpaRepositorio.existeConflictoEnSala(salaId, inicio, fin);
    }

    @Override
    public void eliminar(int id) {
        jpaRepositorio.deleteById(id);
    }
}