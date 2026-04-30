package com.eventsphere.api.infraestructura.configuracion;

import com.eventsphere.api.aplicacion.casouso.entrada.*;
import com.eventsphere.api.aplicacion.casouso.impl.*;
import com.eventsphere.api.dominio.repositorios.*;
import com.eventsphere.api.infraestructura.persistencia.adaptadores.*;
import com.eventsphere.api.infraestructura.persistencia.mapeadores.*;
import com.eventsphere.api.infraestructura.repositorios.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ISalaRepositorio salaRepositorio(ISalaJpaRepositorio jpa,
                                             ISalaJpaMapper mapper) {
        return new SalaRepositorioImpl(jpa, mapper);
    }

    @Bean
    public IEventoRepositorio eventoRepositorio(IEventoJpaRepositorio jpa,
                                                 IEventoJpaMapper mapper) {
        return new EventoRepositorioImpl(jpa, mapper);
    }

    @Bean
    public IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpa,
                                                    IClienteJpaMapper mapper) {
        return new ClienteRepositorioImpl(jpa, mapper);
    }

    @Bean
    public IRecursoRepositorio recursoRepositorio(IRecursoJpaRepositorio jpa,
                                                   IRecursoJpaMapper mapper) {
        return new RecursoRepositorioImpl(jpa, mapper);
    }

    @Bean
    public ISalaUseCase salaUseCase(ISalaRepositorio repositorio) {
        return new SalaUseCaseImpl(repositorio);
    }

    @Bean
    public IEventoUseCase eventoUseCase(IEventoRepositorio eventoRepo,
                                         ISalaRepositorio salaRepo) {
        return new EventoUseCaseImpl(eventoRepo, salaRepo);
    }

    @Bean
    public IClienteUseCase clienteUseCase(IClienteRepositorio repositorio) {
        return new ClienteUseCaseImpl(repositorio);
    }

    @Bean
    public IRecursoUseCase recursoUseCase(IRecursoRepositorio repositorio) {
        return new RecursoUseCaseImpl(repositorio);
    }
}