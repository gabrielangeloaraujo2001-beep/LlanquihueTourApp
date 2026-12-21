package cl.llanquihuetour.exceptions;

//Excepcion para los RUT chilenos con digito verificador invalidos
public class RutInvalidoException extends Exception {
    //Invocamos el constructor Exception que guarda el mensaje del error
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}