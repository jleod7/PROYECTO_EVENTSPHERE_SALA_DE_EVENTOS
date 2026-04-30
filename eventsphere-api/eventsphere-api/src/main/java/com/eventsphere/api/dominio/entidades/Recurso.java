package com.eventsphere.api.dominio.entidades;

public final class Recurso {

	private final int id;
    private final String nombre;
    private final String tipo; // AUDIO, PROYECTOR, ILUMINACION, etc.
    private final boolean disponible;

    public Recurso(int id, String nombre, String tipo, boolean disponible) {
        validar(nombre, tipo);
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.disponible = disponible;
    }

    private void validar(String nombre, String tipo) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre del recurso es requerido");
        if (tipo == null || tipo.trim().isEmpty())
            throw new IllegalArgumentException("El tipo de recurso es requerido");
    }

    public static Recurso crear(String nombre, String tipo) {
        return new Recurso(0, nombre, tipo, true);
    }

    public static Recurso reconstruir(int id, String nombre,
                                       String tipo, boolean disponible) {
        return new Recurso(id, nombre, tipo, disponible);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public boolean isDisponible() { return disponible; }
}
