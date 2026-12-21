package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class PaqueteTuristico implements Registrable {
    private String codigo;
    private String nombre;
    private String itinerario;
    private int duracionHoras;
    private double precioCLP;
    private boolean registrado;

    public PaqueteTuristico(String codigo, String nombre, String itinerario, int duracionHoras, double precioCLP)
            throws DatoInvalidoException {
        setCodigo(codigo);
        setNombre(nombre);
        setItinerario(itinerario);
        setDuracionHoras(duracionHoras);
        setPrecioCLP(precioCLP);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) throws DatoInvalidoException {
        if (codigo == null || codigo.isBlank()) throw new DatoInvalidoException("El codigo del paquete es obligatorio.");
        this.codigo = codigo.trim();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.isBlank()) throw new DatoInvalidoException("El nombre del paquete es obligatorio.");
        this.nombre = nombre.trim();
    }

    public String getItinerario() { return itinerario; }
    public void setItinerario(String itinerario) throws DatoInvalidoException {
        if (itinerario == null || itinerario.isBlank()) throw new DatoInvalidoException("El itinerario es obligatorio.");
        this.itinerario = itinerario.trim();
    }

    public int getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(int duracionHoras) throws DatoInvalidoException {
        if (duracionHoras <= 0) throw new DatoInvalidoException("La duracion debe ser mayor a 0 horas.");
        this.duracionHoras = duracionHoras;
    }

    public double getPrecioCLP() { return precioCLP; }
    public void setPrecioCLP(double precioCLP) throws DatoInvalidoException {
        if (precioCLP < 0) throw new DatoInvalidoException("El precio no puede ser negativo.");
        this.precioCLP = precioCLP;
    }

    @Override
    public String getId() { return codigo; }

    @Override
    public void registrar() { this.registrado = true; }

    @Override
    public String resumen() {
        return "Paquete: " + nombre + " [" + codigo + "] - " + duracionHoras + "h - $" + (long) precioCLP;
    }

    @Override
    public String mostrarDatos() {
        return resumen() + " | Itinerario: " + itinerario + " | Reg: " + registrado;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
