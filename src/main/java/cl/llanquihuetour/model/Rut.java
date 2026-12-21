package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.RutInvalidoException;

// Encapsula y valida un RUT chileno
public class Rut {
    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {
        if (valor == null || valor.isBlank()) {
            throw new RutInvalidoException("El RUT es obligatorio.");
        }
        String limpio = valor.replace(".", "").replace("-", "").trim().toUpperCase();
        if (!limpio.matches("\\d{7,8}[0-9K]")) {
            throw new RutInvalidoException("Formato de RUT invalido: " + valor);
        }
        String cuerpo = limpio.substring(0, limpio.length() - 1);
        char dv = limpio.charAt(limpio.length() - 1);
        if (calcularDv(cuerpo) != dv) {
            throw new RutInvalidoException("Digito verificador invalido para RUT: " + valor);
        }
        this.valor = formatear(cuerpo, dv);
    }

    private char calcularDv(String cuerpo) {
        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) return '0';
        if (resto == 10) return 'K';
        return Character.forDigit(resto, 10);
    }

    private String formatear(String cuerpo, char dv) {
        StringBuilder sb = new StringBuilder();
        int contador = 0;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            sb.append(cuerpo.charAt(i));
            contador++;
            if (contador % 3 == 0 && i != 0) {
                sb.append('.');
            }
        }
        return sb.reverse().append('-').append(dv).toString();
    }

    @Override
    public String toString() {
        return valor;
    }
}
