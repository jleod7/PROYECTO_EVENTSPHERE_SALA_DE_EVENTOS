package com.eventsphere.web.consumo.model.dto.request;

public class EventoRequestDTO {
    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private int asistentesEstimados;
    private int salaId;
    private int clienteId;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
    public int getAsistentesEstimados() { return asistentesEstimados; }
    public void setAsistentesEstimados(int asistentesEstimados) { this.asistentesEstimados = asistentesEstimados; }
    public int getSalaId() { return salaId; }
    public void setSalaId(int salaId) { this.salaId = salaId; }
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
}