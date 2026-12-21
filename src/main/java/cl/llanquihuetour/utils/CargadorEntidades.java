package cl.llanquihuetour.utils;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.exceptions.DatoInvalidoException;
import cl.llanquihuetour.exceptions.RutInvalidoException;
import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.Colaborador;
import cl.llanquihuetour.model.Direccion;
import cl.llanquihuetour.model.Guia;
import cl.llanquihuetour.model.PaqueteTuristico;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.Reserva;
import cl.llanquihuetour.model.Rut;
import cl.llanquihuetour.model.Vehiculo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class CargadorEntidades {

    public List<String> cargarDesdeArchivo(Path rutaArchivo, GestorEntidades gestor) throws IOException {
        List<String> errores = new ArrayList<>();
        //Comprueba si el archivo existe antes de intentar leerlo
        if (!Files.exists(rutaArchivo)) {
            throw new IOException("No se encontro el archivo: " + rutaArchivo.toAbsolutePath());
        }


        List<String> lineas = Files.readAllLines(rutaArchivo, StandardCharsets.UTF_8);
        for (int i = 0; i < lineas.size(); i++) {
            int numeroLinea = i + 1;
            String linea = lineas.get(i).trim();
            if (linea.isEmpty() || linea.startsWith("#")) {
                continue;
            }

            try {
                Registrable entidad = parsearLinea(linea, gestor);
                gestor.agregar(entidad);
            } catch (RutInvalidoException | DatoInvalidoException | IllegalArgumentException e) {
                errores.add("Linea " + numeroLinea + ": " + e.getMessage());
            }
        }
        return errores;
    }


    private Registrable parsearLinea(String linea, GestorEntidades gestor)
            throws RutInvalidoException, DatoInvalidoException {
        String[] partes = linea.split(";", -1);
        String tipo = partes[0].trim().toUpperCase();

        return switch (tipo) {
            case "CLIENTE" -> parsearCliente(partes);
            case "GUIA" -> parsearGuia(partes);
            case "VEHICULO" -> parsearVehiculo(partes);
            case "COLABORADOR" -> parsearColaborador(partes);
            case "PAQUETE" -> parsearPaquete(partes);
            case "RESERVA" -> parsearReserva(partes, gestor);
            default -> throw new DatoInvalidoException("Tipo de entidad desconocido: " + tipo);
        };
    }


    private Cliente parsearCliente(String[] p) throws RutInvalidoException, DatoInvalidoException {
        exigirCampos(p, 11, "CLIENTE");
        Rut rut = new Rut(p[1]);
        Direccion direccion = new Direccion(p[5], p[6], p[7], p[8]);
        int tours = parsearEntero(p[10], "cantidad de tours");
        return new Cliente(rut, p[2], p[3], p[4], direccion, p[9], tours);
    }


    private Guia parsearGuia(String[] p) throws RutInvalidoException, DatoInvalidoException {
        exigirCampos(p, 11, "GUIA");
        Rut rut = new Rut(p[1]);
        Direccion direccion = new Direccion(p[5], p[6], p[7], p[8]);
        int exp = parsearEntero(p[10], "anos de experiencia");
        return new Guia(rut, p[2], p[3], p[4], direccion, p[9], exp);
    }


    private Vehiculo parsearVehiculo(String[] p) throws DatoInvalidoException {
        exigirCampos(p, 6, "VEHICULO");
        boolean activa = parsearBooleano(p[3], "activa");
        int capacidad = parsearEntero(p[5], "capacidad");
        return new Vehiculo(p[1], p[2], activa, p[4], capacidad);
    }


    private Colaborador parsearColaborador(String[] p) throws DatoInvalidoException {
        exigirCampos(p, 6, "COLABORADOR");
        boolean activa = parsearBooleano(p[3], "activa");
        return new Colaborador(p[1], p[2], activa, p[4], p[5]);
    }


    private PaqueteTuristico parsearPaquete(String[] p) throws DatoInvalidoException {
        exigirCampos(p, 6, "PAQUETE");
        int duracion = parsearEntero(p[4], "duracionHoras");
        double precio = parsearDouble(p[5], "precioCLP");
        return new PaqueteTuristico(p[1], p[2], p[3], duracion, precio);
    }


    private Reserva parsearReserva(String[] p, GestorEntidades gestor) throws DatoInvalidoException {
        exigirCampos(p, 9, "RESERVA");
        Cliente cliente = buscarComo(gestor, p[2], Cliente.class, "Cliente");
        Guia guia = buscarComo(gestor, p[3], Guia.class, "Guia");
        Vehiculo vehiculo = buscarComo(gestor, p[4], Vehiculo.class, "Vehiculo");
        PaqueteTuristico paquete = buscarComo(gestor, p[5], PaqueteTuristico.class, "PaqueteTuristico");
        int pasajeros = parsearEntero(p[7], "pasajeros");
        return new Reserva(p[1], cliente, guia, vehiculo, paquete, p[6], pasajeros, p[8]);
    }

    //Busca una entidad por ID en el gestor y se verifica su tipo concreto
    private <T extends Registrable> T buscarComo(GestorEntidades gestor, String id, Class<T> tipo, String etiqueta)
            throws DatoInvalidoException {
        Registrable encontrada = gestor.buscarPorId(id)
                .orElseThrow(() -> new DatoInvalidoException(etiqueta + " no encontrado para ID: " + id));
        if (!tipo.isInstance(encontrada)) {
            throw new DatoInvalidoException("El ID " + id + " no corresponde a un " + etiqueta);
        }
        return tipo.cast(encontrada);
    }


    private void exigirCampos(String[] p, int esperados, String tipo) throws DatoInvalidoException {
        if (p.length < esperados) {
            throw new DatoInvalidoException(
                    tipo + " requiere al menos " + esperados + " campos, llegaron " + p.length
            );
        }
    }

    //Convierte un texto a int usando Integer.parseInt
    private int parsearEntero(String valor, String campo) throws DatoInvalidoException {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Valor numerico invalido para " + campo + ": " + valor);
        }
    }


    private double parsearDouble(String valor, String campo) throws DatoInvalidoException {
        try {
            return Double.parseDouble(valor.trim());
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Valor decimal invalido para " + campo + ": " + valor);
        }
    }

    //Convierte el "true" o "false" a boolean
    private boolean parsearBooleano(String valor, String campo) throws DatoInvalidoException {
        String limpio = valor.trim().toLowerCase();
        if ("true".equals(limpio)) return true;
        if ("false".equals(limpio)) return false;
        throw new DatoInvalidoException("Valor booleano invalido para " + campo + ": " + valor);
    }
}