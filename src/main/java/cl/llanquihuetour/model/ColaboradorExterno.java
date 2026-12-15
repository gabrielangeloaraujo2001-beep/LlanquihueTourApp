package cl.llanquihuetour.model;

public class ColaboradorExterno extends EntidadOperativa {

    private String tipoServicio;
    private String sector;

    public ColaboradorExterno() {
        super();
        this.tipoServicio = "Servicio externo";
        this.sector = "Llanquihue";
    }

    public ColaboradorExterno(String id, String nombre, boolean activo, String tipoServicio, String sector) {
        super(id, nombre, activo);
        this.tipoServicio = tipoServicio;
        this.sector = sector;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        if (tipoServicio != null && !tipoServicio.trim().isEmpty()) {
            this.tipoServicio = tipoServicio.trim();
        }
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        if (sector != null && !sector.trim().isEmpty()) {
            this.sector = sector.trim();
        }
    }

    @Override
    public String mostrarResumen() {
        return "[Colaborador Externo] ID: " + getId()
                + " | Empresa/Convenio: " + getNombre()
                + " | Servicio: " + tipoServicio
                + " | Sector: " + sector
                + " | Estado: " + estadoTexto();
    }
}
