package com.eventsphere.api.infraestructura.persistencia.adaptadores;

import com.eventsphere.api.dominio.entidades.Sala;
import com.eventsphere.api.dominio.repositorios.ISalaRepositorio;
import com.eventsphere.api.infraestructura.persistencia.mapeadores.ISalaJpaMapper;
import com.eventsphere.api.infraestructura.repositorios.ISalaJpaRepositorio;
import java.util.List;
import java.util.Optional;

public class SalaRepositorioImpl implements ISalaRepositorio {

    private final ISalaJpaRepositorio jpaRepositorio;
    private final ISalaJpaMapper mapper;

    public SalaRepositorioImpl(ISalaJpaRepositorio jpaRepositorio,
                                ISalaJpaMapper mapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.mapper = mapper;
    }

    @Override
    public Sala guardar(Sala sala) {
        var entity = mapper.toEntity(sala);
        var guardado = jpaRepositorio.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    public Optional<Sala> buscarPorId(int id) {
        return jpaRepositorio.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Sala> listarTodas() {
        return jpaRepositorio.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Sala> listarActivas() {
        return jpaRepositorio.findByActivaTrue()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepositorio.deleteById(id);
    }
}