package com.eventsphere.api.aplicacion.casouso.entrada;

import com.eventsphere.api.dominio.entidades.Cliente;
import java.util.List;

public interface IClienteUseCase {
    Cliente crear(Cliente cliente);
    Cliente obtenerPorId(int id);
    List<Cliente> listar();
    void eliminar(int id);
}