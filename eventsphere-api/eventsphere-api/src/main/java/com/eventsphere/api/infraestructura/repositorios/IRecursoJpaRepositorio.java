package com.eventsphere.api.infraestructura.repositorios;

import com.eventsphere.api.infraestructura.persistencia.jpa.RecursoJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRecursoJpaRepositorio extends JpaRepository<RecursoJpa, Integer> {
}
