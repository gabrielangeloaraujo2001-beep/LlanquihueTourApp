package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.Vehiculo;
import java.util.ArrayList;

public class GestorEntidades {

    //Se crea una lista con arrayList
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    //Se fija que no sea nulo el dato
    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }
    
    //Se extraye la lista de datos de Registrable
    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    
    public String listarResumenes() {
        //Revisa si la lista esta vacia
        if (entidades.isEmpty()) {
            return "No hay entidades registradas todavía.\n";
        }
        //Herramienta para armar texto
        StringBuilder sb = new StringBuilder();
        //Cada dato de la lista se le ejecuta un mostrar resumen
        for (Registrable item : entidades) {
            sb.append(item.mostrarResumen()).append("\n");
        }
        return sb.toString();
    }
    
    //Lee la lista y analiza con instanceof si cada dato pertenece a su tipo correspondiente
    public String analizarPorTipo() {
        //Revisa que la lista no este vacia
        if (entidades.isEmpty()) {
            return "No hay registros para analizar.\n";
        }
        
        int totalGuias = 0;
        int totalVehiculos = 0;
        int totalColaboradores = 0;
        int capacidadTotalPasajeros = 0;
        int sumaExperienciaGuias = 0;

        StringBuilder detalle = new StringBuilder();
        detalle.append("=== DETALLE POLIMÓRFICO (instanceof) ===\n\n");

        for (Registrable item : entidades) {
            detalle.append(item.mostrarResumen()).append("\n");          
            
            //Se pregunta si el dato es un Guiaturistico y si lo es se convierte en el variable guia
            if (item instanceof GuiaTuristico guia) {
                totalGuias++;
                //Para evitar el uso de la ñ usare ios
                //Se suma uno al contador de guias y tambien se decide es guia senior o en formacion
                sumaExperienciaGuias += guia.getAniosExperiencia();
                String nivel = guia.getAniosExperiencia() >= 5 ? "Guía senior" : "Guía en formación";
                detalle.append("   -> Clasificación: ").append(nivel)
                        .append(" (").append(guia.getEspecialidad()).append(")\n");  
            
            //Se hace lo mismo con vehiculo
            } else if (item instanceof Vehiculo vehiculo) {
                totalVehiculos++;
                capacidadTotalPasajeros += vehiculo.getCapacidad();
                String tipoTransporte = vehiculo.getCapacidad() >= 12 ? "Traslado grupal" : "Traslado reducido";
                detalle.append("   -> Operación: ").append(tipoTransporte)
                        .append(" | Patente: ").append(vehiculo.getPatente()).append("\n");

            //Parecido a lo anterior pero solo se muestra el tipo de servicio y sector
            } else if (item instanceof ColaboradorExterno colaborador) {
                totalColaboradores++;
                detalle.append("   -> Convenio: ").append(colaborador.getTipoServicio())
                        .append(" en ").append(colaborador.getSector()).append("\n");
            }
            detalle.append("\n");
        }

        //Calcula el promedio de la experiencia y el texto de estadistica final
        double promedioExp = totalGuias > 0 ? (double) sumaExperienciaGuias / totalGuias : 0.0;

        detalle.append("=== RESUMEN GENERAL ===\n");
        detalle.append("Total registrados: ").append(entidades.size()).append("\n");
        detalle.append("Guías turísticos: ").append(totalGuias)
                .append(" (Promedio exp.: ").append(String.format("%.1f", promedioExp)).append(" años)\n");
        detalle.append("Vehículos: ").append(totalVehiculos)
                .append(" (Capacidad acumulada: ").append(capacidadTotalPasajeros).append(" pasajeros)\n");
        detalle.append("Colaboradores externos: ").append(totalColaboradores).append("\n");

        return detalle.toString();
    }
}
