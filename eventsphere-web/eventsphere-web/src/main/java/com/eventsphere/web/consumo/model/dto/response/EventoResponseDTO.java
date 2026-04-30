package com.eventsphere.web.consumo.model.dto.response;

public class EventoResponseDTO {
    private int id;
    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private int asistentesEstimados;
    private String estado;
    private int salaId;
    private int clienteId;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
    public int getAsistentesEstimados() { return asistentesEstimados; }
    public void setAsistentesEstimados(int v) { this.asistentesEstimados = v; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getSalaId() { return salaId; }
    public void setSalaId(int salaId) { this.salaId = salaId; }
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
}