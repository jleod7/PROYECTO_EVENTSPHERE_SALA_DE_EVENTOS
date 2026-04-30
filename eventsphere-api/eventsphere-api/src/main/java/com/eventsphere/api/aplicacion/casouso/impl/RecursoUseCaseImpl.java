package com.eventsphere.api.aplicacion.casouso.impl;

import com.eventsphere.api.aplicacion.casouso.entrada.IRecursoUseCase;
import com.eventsphere.api.dominio.entidades.Recurso;
import com.eventsphere.api.dominio.repositorios.IRecursoRepositorio;
import java.util.List;

public class RecursoUseCaseImpl implements IRecursoUseCase {

    private final IRecursoRepositorio repositorio;

    public RecursoUseCaseImpl(IRecursoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Recurso crear(Recurso recurso) {
        return repositorio.guardar(recurso);
    }

    @Override
    public Recurso obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Recurso no encontrado"));
    }

    @Override
    public List<Recurso> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}