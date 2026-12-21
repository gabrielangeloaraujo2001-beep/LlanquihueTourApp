package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

//Se crea la clase abstracta de los datos operativos
public abstract class EntidadOperativa implements Registrable {
    private String codigo;
    private String nombre;
    private boolean activa;
    private boolean registrado;

    protected EntidadOperativa(String codigo, String nombre, boolean activa) throws DatoInvalidoException {
        setCodigo(codigo);
        setNombre(nombre);
        setActiva(activa);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) throws DatoInvalidoException {
        if (codigo == null || codigo.isBlank()) throw new DatoInvalidoException("El codigo es obligatorio.");
        this.codigo = codigo.trim();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.isBlank()) throw new DatoInvalidoException("El nombre es obligatorio.");
        this.nombre = nombre.trim();
    }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public boolean isRegistrado() { return registrado; }

    @Override
    public String getId() { return codigo; }

    @Override
    public void registrar() { this.registrado = true; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " [" + (activa ? "Activa" : "Inactiva") + "]";
    }
}