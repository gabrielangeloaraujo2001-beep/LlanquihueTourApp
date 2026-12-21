package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class Vehiculo extends EntidadOperativa {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String codigo, String nombre, boolean activa, String patente, int capacidadPasajeros)
            throws DatoInvalidoException {
        super(codigo, nombre, activa);
        setPatente(patente);
        setCapacidadPasajeros(capacidadPasajeros);
    }

    public String getPatente() { return patente; }
    public void setPatente(String patente) throws DatoInvalidoException {
        if (patente == null || patente.isBlank()) throw new DatoInvalidoException("La patente es obligatoria.");
        this.patente = patente.trim().toUpperCase();
    }

    public int getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setCapacidadPasajeros(int capacidadPasajeros) throws DatoInvalidoException {
        if (capacidadPasajeros <= 0) throw new DatoInvalidoException("La capacidad debe ser mayor a 0.");
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String resumen() {
        return "Vehiculo: " + getNombre() + " [" + getId() + "] - Patente: " + patente + " - Cap: " + capacidadPasajeros;
    }

    @Override
    public String mostrarDatos() {
        return resumen() + " | Estado: " + (isActiva() ? "Activo" : "Inactivo");
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}