package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public abstract class Persona implements Registrable {
    private Rut rut;
    private String nombre;
    private String correo;
    private String telefono;
    private Direccion direccion;
    private boolean registrado;

    protected Persona(Rut rut, String nombre, String correo, String telefono, Direccion direccion)
            throws DatoInvalidoException {
        setRut(rut);
        setNombre(nombre);
        setCorreo(correo);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public Rut getRut() { return rut; }
    public void setRut(Rut rut) throws DatoInvalidoException {
        if (rut == null) throw new DatoInvalidoException("El RUT es obligatorio.");
        this.rut = rut;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.isBlank()) throw new DatoInvalidoException("El nombre es obligatorio.");
        this.nombre = nombre.trim();
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = (correo == null) ? "" : correo.trim(); }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = (telefono == null) ? "" : telefono.trim(); }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    public boolean isRegistrado() { return registrado; }

    @Override
    public String getId() { return rut.toString(); }

    @Override
    public void registrar() { this.registrado = true; }

    @Override
    public String toString() {
        return nombre + " (" + rut + ") - " + (direccion != null ? direccion : "Sin direccion");
    }
}