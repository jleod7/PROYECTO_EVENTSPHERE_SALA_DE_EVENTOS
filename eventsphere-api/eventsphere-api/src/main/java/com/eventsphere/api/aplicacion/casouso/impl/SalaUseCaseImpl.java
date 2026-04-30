package com.eventsphere.api.aplicacion.casouso.impl;

import com.eventsphere.api.aplicacion.casouso.entrada.ISalaUseCase;
import com.eventsphere.api.dominio.entidades.Sala;
import com.eventsphere.api.dominio.repositorios.ISalaRepositorio;
import java.util.List;

public class SalaUseCaseImpl implements ISalaUseCase {

    private final ISalaRepositorio repositorio;

    public SalaUseCaseImpl(ISalaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Sala crear(Sala sala) {
        return repositorio.guardar(sala);
    }

    @Override
    public Sala obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Sala no encontrada"));
    }

    @Override
    public List<Sala> listar() {
        return repositorio.listarTodas();
    }

    @Override
    public List<Sala> listarActivas() {
        return repositorio.listarActivas();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}