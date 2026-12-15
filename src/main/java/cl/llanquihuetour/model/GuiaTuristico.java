package cl.llanquihuetour.model;

public class GuiaTuristico extends EntidadOperativa {

    private String especialidad;
    private int aniosExperiencia;

    public GuiaTuristico() {
        super();
        this.especialidad = "General";
        this.aniosExperiencia = 0;
    }

    public GuiaTuristico(String id, String nombre, boolean activo, String especialidad, int aniosExperiencia) {
        super(id, nombre, activo);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad != null && !especialidad.trim().isEmpty()) {
            this.especialidad = especialidad.trim();
        }
    }

    //Para evitar el uso de la ñ usare ios
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia >= 0) {
            this.aniosExperiencia = aniosExperiencia;
        }
    }

    @Override
    public String mostrarResumen() {
        return "[Guía Turístico] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Especialidad: " + especialidad
                + " | Experiencia: " + aniosExperiencia + " años"
                + " | Estado: " + estadoTexto();
    }
}
