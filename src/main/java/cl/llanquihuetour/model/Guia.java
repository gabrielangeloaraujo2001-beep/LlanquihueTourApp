package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class Guia extends Persona {
    private String especialidad;
    private int aniosExperiencia;

    public Guia(Rut rut, String nombre, String correo, String telefono, Direccion direccion,
                String especialidad, int aniosExperiencia) throws DatoInvalidoException {
        super(rut, nombre, correo, telefono, direccion);
        setEspecialidad(especialidad);
        setAniosExperiencia(aniosExperiencia);
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) throws DatoInvalidoException {
        if (especialidad == null || especialidad.isBlank()) throw new DatoInvalidoException("La especialidad es obligatoria.");
        this.especialidad = especialidad.trim();
    }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) throws DatoInvalidoException {
        if (aniosExperiencia < 0) throw new DatoInvalidoException("La experiencia no puede ser negativa.");
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String resumen() {
        return "Guia: " + getNombre() + " (" + getId() + ") - " + especialidad + " - Exp: " + aniosExperiencia + " anios";
    }

    @Override
    public String mostrarDatos() {
        return resumen() + " | Tel: " + getTelefono();
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
