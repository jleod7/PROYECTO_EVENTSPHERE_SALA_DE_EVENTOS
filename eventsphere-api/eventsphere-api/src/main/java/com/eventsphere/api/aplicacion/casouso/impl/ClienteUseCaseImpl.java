package com.eventsphere.api.aplicacion.casouso.impl;

import com.eventsphere.api.aplicacion.casouso.entrada.IClienteUseCase;
import com.eventsphere.api.dominio.entidades.Cliente;
import com.eventsphere.api.dominio.repositorios.IClienteRepositorio;
import java.util.List;

public class ClienteUseCaseImpl implements IClienteUseCase {

    private final IClienteRepositorio repositorio;

    public ClienteUseCaseImpl(IClienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Cliente crear(Cliente cliente) {
        return repositorio.guardar(cliente);
    }

    @Override
    public Cliente obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public List<Cliente> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}