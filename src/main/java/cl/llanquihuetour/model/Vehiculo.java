package cl.llanquihuetour.model;

public class Vehiculo extends EntidadOperativa {

    private String patente;
    private int capacidad;

    public Vehiculo() {
        super();
        this.patente = "SIN-PAT";
        this.capacidad = 1;
    }

    public Vehiculo(String id, String nombre, boolean activo, String patente, int capacidad) {
        super(id, nombre, activo);
        this.patente = patente;
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente != null && !patente.trim().isEmpty()) {
            this.patente = patente.trim().toUpperCase();
        }
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad > 0) {
            this.capacidad = capacidad;
        }
    }

    @Override
    public String mostrarResumen() {
        return "[Vehículo] ID: " + getId()
                + " | Unidad: " + getNombre()
                + " | Patente: " + patente
                + " | Capacidad: " + capacidad + " pasajeros"
                + " | Estado: " + estadoTexto();
    }
}
