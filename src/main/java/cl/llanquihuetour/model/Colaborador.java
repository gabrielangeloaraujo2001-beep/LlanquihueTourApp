package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class Colaborador extends EntidadOperativa {
    private String rubro;
    private String sector;

    public Colaborador(String codigo, String nombre, boolean activa, String rubro, String sector)
            throws DatoInvalidoException {
        super(codigo, nombre, activa);
        setRubro(rubro);
        setSector(sector);
    }

    public String getRubro() { return rubro; }
    public void setRubro(String rubro) throws DatoInvalidoException {
        if (rubro == null || rubro.isBlank()) throw new DatoInvalidoException("El rubro es obligatorio.");
        this.rubro = rubro.trim();
    }

    public String getSector() { return sector; }
    public void setSector(String sector) throws DatoInvalidoException {
        if (sector == null || sector.isBlank()) throw new DatoInvalidoException("El sector es obligatorio.");
        this.sector = sector.trim();
    }

    @Override
    public String resumen() {
        return "Colaborador: " + getNombre() + " [" + getId() + "] - " + rubro + " (" + sector + ")";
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