package com.eventsphere.api.dominio.repositorios;

import com.eventsphere.api.dominio.entidades.Cliente;
import java.util.List;
import java.util.Optional;

public interface IClienteRepositorio {
    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(int id);
    List<Cliente> listarTodos();
    void eliminar(int id);
}