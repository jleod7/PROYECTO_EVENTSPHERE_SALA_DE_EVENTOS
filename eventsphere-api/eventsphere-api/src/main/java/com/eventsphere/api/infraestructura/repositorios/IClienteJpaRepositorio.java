package com.eventsphere.api.infraestructura.repositorios;

import com.eventsphere.api.infraestructura.persistencia.jpa.ClienteJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteJpaRepositorio extends JpaRepository<ClienteJpa, Integer> {
}