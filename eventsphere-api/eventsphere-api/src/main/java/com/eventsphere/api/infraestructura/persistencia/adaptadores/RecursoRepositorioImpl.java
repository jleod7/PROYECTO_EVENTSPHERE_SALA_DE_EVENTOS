package com.eventsphere.api.infraestructura.persistencia.adaptadores;

import com.eventsphere.api.dominio.entidades.Recurso;
import com.eventsphere.api.dominio.repositorios.IRecursoRepositorio;
import com.eventsphere.api.infraestructura.persistencia.mapeadores.IRecursoJpaMapper;
import com.eventsphere.api.infraestructura.repositorios.IRecursoJpaRepositorio;
import java.util.List;
import java.util.Optional;

public class RecursoRepositorioImpl implements IRecursoRepositorio {

    private final IRecursoJpaRepositorio jpaRepositorio;
    private final IRecursoJpaMapper mapper;

    public RecursoRepositorioImpl(IRecursoJpaRepositorio jpaRepositorio,
                                   IRecursoJpaMapper mapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.mapper = mapper;
    }

    @Override
    public Recurso guardar(Recurso recurso) {
        var entity = mapper.toEntity(recurso);
        var guardado = jpaRepositorio.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    public Optional<Recurso> buscarPorId(int id) {
        return jpaRepositorio.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Recurso> listarTodos() {
        return jpaRepositorio.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepositorio.deleteById(id);
    }
}