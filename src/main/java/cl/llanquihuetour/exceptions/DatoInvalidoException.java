package cl.llanquihuetour.exceptions;

//Excepcion para las reglas de negocio y formatos invalidos en los datos
public class DatoInvalidoException extends Exception {
    //Invocamos el constructor Exception que guarda el mensaje del error
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}