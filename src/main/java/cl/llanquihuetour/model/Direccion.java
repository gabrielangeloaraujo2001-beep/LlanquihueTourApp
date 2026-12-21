package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

public class Direccion {
    private String calle;
    private String numero;
    private String comuna;
    private String ciudad;

    public Direccion(String calle, String numero, String comuna, String ciudad) throws DatoInvalidoException {
        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
        setCiudad(ciudad);
    }

    public String getCalle() { return calle; }
    public void setCalle(String calle) throws DatoInvalidoException {
        if (calle == null || calle.isBlank()) throw new DatoInvalidoException("La calle es obligatoria.");
        this.calle = calle.trim();
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = (numero == null) ? "" : numero.trim(); }

    public String getComuna() { return comuna; }
    public void setComuna(String comuna) throws DatoInvalidoException {
        if (comuna == null || comuna.isBlank()) throw new DatoInvalidoException("La comuna es obligatoria.");
        this.comuna = comuna.trim();
    }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) throws DatoInvalidoException {
        if (ciudad == null || ciudad.isBlank()) throw new DatoInvalidoException("La ciudad es obligatoria.");
        this.ciudad = ciudad.trim();
    }

    @Override
    public String toString() {
        String base = numero.isBlank() ? calle : calle + " " + numero;
        return base + ", " + comuna + ", " + ciudad;
    }
}