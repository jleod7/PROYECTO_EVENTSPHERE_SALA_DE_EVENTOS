package com.eventsphere.api.dominio.entidades;

public final class Cliente {

	private final int id;
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;

    public Cliente(int id, String nombre, String apellido,
                   String email, String telefono) {
        validar(nombre, apellido, email, telefono);
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
    }

    private void validar(String nombre, String apellido,
                         String email, String telefono) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre es requerido");
        if (apellido == null || apellido.trim().isEmpty())
            throw new IllegalArgumentException("Apellido es requerido");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
            throw new IllegalArgumentException("Email inválido");
        if (telefono == null || telefono.trim().isEmpty())
            throw new IllegalArgumentException("Teléfono es requerido");
    }

    public static Cliente crear(String nombre, String apellido,
                                 String email, String telefono) {
        return new Cliente(0, nombre, apellido, email, telefono);
    }

    public static Cliente reconstruir(int id, String nombre, String apellido,
                                       String email, String telefono) {
        return new Cliente(id, nombre, apellido, email, telefono);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
}
