package com.eventsphere.api.infraestructura.persistencia.adaptadores;

import com.eventsphere.api.dominio.entidades.Cliente;
import com.eventsphere.api.dominio.repositorios.IClienteRepositorio;
import com.eventsphere.api.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.eventsphere.api.infraestructura.repositorios.IClienteJpaRepositorio;
import java.util.List;
import java.util.Optional;

public class ClienteRepositorioImpl implements IClienteRepositorio {

    private final IClienteJpaRepositorio jpaRepositorio;
    private final IClienteJpaMapper mapper;

    public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepositorio,
                                   IClienteJpaMapper mapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.mapper = mapper;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        var entity = mapper.toEntity(cliente);
        var guardado = jpaRepositorio.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    public Optional<Cliente> buscarPorId(int id) {
        return jpaRepositorio.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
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