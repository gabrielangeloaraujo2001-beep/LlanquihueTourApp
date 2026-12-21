package cl.llanquihuetour.model;

//La Interfaz que establece el contrato comun para todas las entidades
public interface Registrable {
    //Para que se retorne el identificador unico del registro
    String getId();
    String resumen();
    void registrar();
    String mostrarDatos();
}