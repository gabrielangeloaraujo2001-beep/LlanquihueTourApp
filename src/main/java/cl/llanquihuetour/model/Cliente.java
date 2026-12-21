package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class Cliente extends Persona {
    private String categoria;
    private int cantidadTours;

    public Cliente(Rut rut, String nombre, String correo, String telefono, Direccion direccion,
                   String categoria, int cantidadTours) throws DatoInvalidoException {
        super(rut, nombre, correo, telefono, direccion);
        setCategoria(categoria);
        setCantidadTours(cantidadTours);
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) throws DatoInvalidoException {
        if (categoria == null || categoria.isBlank()) throw new DatoInvalidoException("La categoria es obligatoria.");
        this.categoria = categoria.trim();
    }

    public int getCantidadTours() { return cantidadTours; }
    public void setCantidadTours(int cantidadTours) throws DatoInvalidoException {
        if (cantidadTours < 0) throw new DatoInvalidoException("La cantidad de tours no puede ser negativa.");
        this.cantidadTours = cantidadTours;
    }

    @Override
    public String resumen() {
        return "Cliente: " + getNombre() + " (" + getId() + ") - " + categoria + " - Tours: " + cantidadTours;
    }

    @Override
    public String mostrarDatos() {
        return resumen() + " | Correo: " + getCorreo() + " | Dir: " + getDireccion();
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}