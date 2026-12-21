package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.DatoInvalidoException;

//Se registra y crea una reserva vinculando al cliente, guia, vehiculo y paquete turistico.
public class Reserva implements Registrable {
    private String codigoReserva;
    private Cliente cliente;
    private Guia guia;
    private Vehiculo vehiculo;
    private PaqueteTuristico paquete;
    private String fecha;
    private int pasajeros;
    private String estado;
    private boolean registrado;

    public Reserva(String codigoReserva, Cliente cliente, Guia guia, Vehiculo vehiculo,
                   PaqueteTuristico paquete, String fecha, int pasajeros, String estado)
            throws DatoInvalidoException {
        setCodigoReserva(codigoReserva);
        setCliente(cliente);
        setGuia(guia);
        setVehiculo(vehiculo);
        setPaquete(paquete);
        setFecha(fecha);
        setPasajeros(pasajeros);
        setEstado(estado);
    }

    public String getCodigoReserva() { return codigoReserva; }
    public void setCodigoReserva(String codigoReserva) throws DatoInvalidoException {
        if (codigoReserva == null || codigoReserva.isBlank()) throw new DatoInvalidoException("Codigo de reserva obligatorio.");
        this.codigoReserva = codigoReserva.trim();
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) throws DatoInvalidoException {
        if (cliente == null) throw new DatoInvalidoException("Cliente obligatorio en la reserva.");
        this.cliente = cliente;
    }

    public Guia getGuia() { return guia; }
    public void setGuia(Guia guia) throws DatoInvalidoException {
        if (guia == null) throw new DatoInvalidoException("Guia obligatorio en la reserva.");
        this.guia = guia;
    }

    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) throws DatoInvalidoException {
        if (vehiculo == null) throw new DatoInvalidoException("Vehiculo obligatorio en la reserva.");
        this.vehiculo = vehiculo;
    }

    public PaqueteTuristico getPaquete() { return paquete; }
    public void setPaquete(PaqueteTuristico paquete) throws DatoInvalidoException {
        if (paquete == null) throw new DatoInvalidoException("Paquete obligatorio en la reserva.");
        this.paquete = paquete;
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) throws DatoInvalidoException {
        if (fecha == null || fecha.isBlank()) throw new DatoInvalidoException("Fecha obligatoria.");
        this.fecha = fecha.trim();
    }

    public int getPasajeros() { return pasajeros; }
    public void setPasajeros(int pasajeros) throws DatoInvalidoException {
        if (pasajeros <= 0) throw new DatoInvalidoException("Pasajeros debe ser mayor a 0.");
        if (vehiculo != null && pasajeros > vehiculo.getCapacidadPasajeros()) {
            throw new DatoInvalidoException("Pasajeros exceden la capacidad del vehiculo.");
        }
        this.pasajeros = pasajeros;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) throws DatoInvalidoException {
        if (estado == null || estado.isBlank()) throw new DatoInvalidoException("Estado obligatorio.");
        this.estado = estado.trim();
    }

    @Override
    public String getId() { return codigoReserva; }

    @Override
    public void registrar() { this.registrado = true; }

    @Override
    public String resumen() {
        return "Reserva [" + codigoReserva + "] " + fecha + " - " + cliente.getNombre()
                + " -> " + paquete.getNombre() + " (" + estado + ")";
    }

    @Override
    public String mostrarDatos() {
        return resumen() + " | Guia: " + guia.getNombre() + " | Vehiculo: " + vehiculo.getCodigo()
                + " | Pax: " + pasajeros;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
