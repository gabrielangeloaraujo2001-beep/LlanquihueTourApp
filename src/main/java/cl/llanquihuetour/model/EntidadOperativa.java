package cl.llanquihuetour.model;


public abstract class EntidadOperativa implements Registrable {

    private String id;
    private String nombre;
    private boolean activo;

    
    public EntidadOperativa() {
        this.id = "SIN-ID";
        this.nombre = "Sin nombre";
        this.activo = true;
    }

    public EntidadOperativa(String id, String nombre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String estadoTexto() {
        return activo ? "Activo" : "Inactivo";
    }
}
