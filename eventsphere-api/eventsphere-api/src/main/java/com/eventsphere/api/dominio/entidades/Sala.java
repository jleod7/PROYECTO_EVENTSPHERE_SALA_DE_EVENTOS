package com.eventsphere.api.dominio.entidades;

public final class Sala {
	
	private final int id;
    private final String nombre;
    private final int capacidad;
    private final String descripcion;
    private final boolean activa;

    public Sala(int id, String nombre, int capacidad, String descripcion, boolean activa) {
        validar(nombre, capacidad);
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.descripcion = descripcion;
        this.activa = activa;
    }

    private void validar(String nombre, int capacidad) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de la sala es requerido");
        if (capacidad <= 0)
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
    }

    public static Sala crear(String nombre, int capacidad, String descripcion) {
        return new Sala(0, nombre, capacidad, descripcion, true);
    }

    public static Sala reconstruir(int id, String nombre, int capacidad,
                                   String descripcion, boolean activa) {
        return new Sala(id, nombre, capacidad, descripcion, activa);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public String getDescripcion() { return descripcion; }
    public boolean isActiva() { return activa; }
}


