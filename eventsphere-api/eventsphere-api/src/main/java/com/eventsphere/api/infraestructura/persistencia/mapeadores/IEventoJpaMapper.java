package com.eventsphere.api.infraestructura.persistencia.mapeadores;

import com.eventsphere.api.dominio.entidades.Evento;
import com.eventsphere.api.infraestructura.persistencia.jpa.ClienteJpa;
import com.eventsphere.api.infraestructura.persistencia.jpa.EventoJpa;
import com.eventsphere.api.infraestructura.persistencia.jpa.SalaJpa;
import org.springframework.stereotype.Component;

@Component
public class IEventoJpaMapper {

    public Evento toDomain(EventoJpa entity) {
        if (entity == null) return null;

        int salaId = 0;
        if (entity.getSala() != null) {
            salaId = entity.getSala().getId();
        }

        int clienteId = 0;
        if (entity.getCliente() != null) {
            clienteId = entity.getCliente().getId();
        }

        return Evento.reconstruir(
                entity.getId(),
                entity.getNombre(),
                entity.getFechaInicio(),
                entity.getFechaFin(),
                entity.getAsistentesEstimados(),
                entity.getEstado(),
                salaId,
                clienteId
        );
    }

    public EventoJpa toEntity(Evento evento) {
        if (evento == null) return null;

        EventoJpa entity = new EventoJpa();
        entity.setId(evento.getId());
        entity.setNombre(evento.getNombre());
        entity.setFechaInicio(evento.getFechaInicio());
        entity.setFechaFin(evento.getFechaFin());
        entity.setAsistentesEstimados(evento.getAsistentesEstimados());
        entity.setEstado(evento.getEstado());

        if (evento.getSalaId() > 0) {
            SalaJpa sala = new SalaJpa();
            sala.setId(evento.getSalaId());
            entity.setSala(sala);
        }

        if (evento.getClienteId() > 0) {
            ClienteJpa cliente = new ClienteJpa();
            cliente.setId(evento.getClienteId());
            entity.setCliente(cliente);
        }

        return entity;
    }
}