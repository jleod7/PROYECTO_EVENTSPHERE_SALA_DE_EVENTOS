package com.eventsphere.api.infraestructura.repositorios;

import com.eventsphere.api.infraestructura.persistencia.jpa.SalaJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ISalaJpaRepositorio extends JpaRepository<SalaJpa, Integer> {
    List<SalaJpa> findByActivaTrue();
}