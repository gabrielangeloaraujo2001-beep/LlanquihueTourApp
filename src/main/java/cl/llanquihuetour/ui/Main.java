package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.utils.CargadorEntidades;

import javax.swing.SwingUtilities;
import java.nio.file.Path;
import java.util.List;

// Punto de entrada de la aplicacion: carga datos iniciales y abre VentanaPrincipal en Swing.
public class Main {
    // Crea gestor y cargador, lee data/entidades.txt informando errores por stderr y muestra la ventana.
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        CargadorEntidades cargador = new CargadorEntidades();

        try {
            List<String> errores = cargador.cargarDesdeArchivo(Path.of("data", "entidades.txt"), gestor);
            for (String err : errores) {
                // System.err imprime advertencias de lineas invalidas en la consola de error.
                System.err.println(err);
            }
        } catch (Exception e) {
            System.err.println("Error al cargar entidades: " + e.getMessage());
        }

        // SwingUtilities.invokeLater agenda la creacion y apertura de la GUI en el Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(gestor);
            ventana.setVisible(true);
        });
    }
}