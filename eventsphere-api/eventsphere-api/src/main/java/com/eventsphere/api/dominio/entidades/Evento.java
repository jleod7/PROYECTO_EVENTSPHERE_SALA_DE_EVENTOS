package com.eventsphere.api.dominio.entidades;

import java.time.LocalDateTime;

public final class Evento {

	private final int id;
    private final String nombre;
    private final LocalDateTime fechaInicio;
    private final LocalDateTime fechaFin;
    private final int asistentesEstimados;
    private final String estado; // PROGRAMADO, CANCELADO
    private final int salaId;
    private final int clienteId;

    public Evento(int id, String nombre, LocalDateTime fechaInicio,
                  LocalDateTime fechaFin, int asistentesEstimados,
                  String estado, int salaId, int clienteId) {
        validar(nombre, fechaInicio, fechaFin, asistentesEstimados);
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.asistentesEstimados = asistentesEstimados;
        this.estado = estado;
        this.salaId = salaId;
        this.clienteId = clienteId;
    }

    private void validar(String nombre, LocalDateTime inicio,
                         LocalDateTime fin, int asistentes) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre del evento es requerido");
        if (inicio == null || fin == null)
            throw new IllegalArgumentException("Las fechas son requeridas");
        if (!fin.isAfter(inicio))
            throw new IllegalArgumentException("La fecha fin debe ser posterior a la fecha inicio");
        if (asistentes <= 0)
            throw new IllegalArgumentException("Los asistentes estimados deben ser mayores a 0");
    }

    public static Evento crear(String nombre, LocalDateTime fechaInicio,
                                LocalDateTime fechaFin, int asistentesEstimados,
                                int salaId, int clienteId) {
        return new Evento(0, nombre, fechaInicio, fechaFin,
                asistentesEstimados, "PROGRAMADO", salaId, clienteId);
    }

    public static Evento reconstruir(int id, String nombre, LocalDateTime fechaInicio,
                                      LocalDateTime fechaFin, int asistentesEstimados,
                                      String estado, int salaId, int clienteId) {
        return new Evento(id, nombre, fechaInicio, fechaFin,
                asistentesEstimados, estado, salaId, clienteId);
    }

    public Evento cancelar() {
        return new Evento(id, nombre, fechaInicio, fechaFin,
                asistentesEstimados, "CANCELADO", salaId, clienteId);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public LocalDateTime getFechaFin() { return fechaFin; }
    public int getAsistentesEstimados() { return asistentesEstimados; }
    public String getEstado() { return estado; }
    public int getSalaId() { return salaId; }
    public int getClienteId() { return clienteId; }
}