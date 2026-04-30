package com.eventsphere.api.infraestructura.repositorios;

import com.eventsphere.api.infraestructura.persistencia.jpa.EventoJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface IEventoJpaRepositorio extends JpaRepository<EventoJpa, Integer> {

    // Eventos del mes actual - CORREGIDO
    @Query("SELECT e FROM EventoJpa e WHERE " +
           "e.fechaInicio >= :inicioMes AND e.fechaInicio < :finMes")
    List<EventoJpa> findEventosMesActual(
            @Param("inicioMes") LocalDateTime inicioMes,
            @Param("finMes") LocalDateTime finMes);

    // Regla #1: máximo 6 eventos por día - CORREGIDO
    @Query("SELECT COUNT(e) FROM EventoJpa e WHERE " +
           "e.fechaInicio >= :inicioDia AND e.fechaInicio < :finDia " +
           "AND e.estado = 'PROGRAMADO'")
    long countEventosProgramadosPorFecha(
            @Param("inicioDia") LocalDateTime inicioDia,
            @Param("finDia") LocalDateTime finDia);

    // Regla #2: máximo 3 eventos simultáneos
    @Query("SELECT COUNT(e) FROM EventoJpa e WHERE " +
           "e.estado = 'PROGRAMADO' AND " +
           "e.fechaInicio < :fin AND e.fechaFin > :inicio")
    long countEventosSolapados(
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin);

    // Conflicto en sala
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
           "FROM EventoJpa e WHERE " +
           "e.sala.id = :salaId AND e.estado = 'PROGRAMADO' AND " +
           "e.fechaInicio < :fin AND e.fechaFin > :inicio")
    boolean existeConflictoEnSala(
            @Param("salaId") int salaId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin);

    @Query("SELECT e FROM EventoJpa e WHERE e.sala.id = :salaId")
    List<EventoJpa> findBySalaId(@Param("salaId") int salaId);
}