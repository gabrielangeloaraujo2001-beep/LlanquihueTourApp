package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.Colaborador;
import cl.llanquihuetour.model.Guia;
import cl.llanquihuetour.model.PaqueteTuristico;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.Reserva;
import cl.llanquihuetour.model.Vehiculo;
import cl.llanquihuetour.utils.CargadorEntidades;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

//La ventana Swing que se le presentara al usuario
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;
    private final CargadorEntidades cargador = new CargadorEntidades();
    private final Path rutaArchivo = Path.of("data", "entidades.txt");

    private final DefaultTableModel modeloTabla;
    private final JComboBox<String> comboTipo;
    private final JTextField campoBusqueda;
    private final JLabel etiquetaEstado;

    //Se configura las dimensiones y demas caracteristicas de la ventana
    public VentanaPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;

        setTitle("LlanquihueTourApp");
        setSize(920, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        comboTipo = new JComboBox<>(new String[]{
                "Todos", "Cliente", "Guia", "Vehiculo", "Colaborador", "Paquete", "Reserva"
        });
        campoBusqueda = new JTextField(16);
        JButton botonBuscar = new JButton("Buscar ID");
        JButton botonRecargar = new JButton("Recargar");

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(new JLabel("Tipo:"));
        panelSuperior.add(comboTipo);
        panelSuperior.add(new JLabel("ID / RUT / Codigo:"));
        panelSuperior.add(campoBusqueda);
        panelSuperior.add(botonBuscar);
        panelSuperior.add(botonRecargar);

        modeloTabla = new DefaultTableModel(new String[]{"Tipo", "ID", "Resumen"}, 0) {
            //Importantisimo para evitar que el usuario edite las celdas
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);

        etiquetaEstado = new JLabel("Listo");
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelInferior.add(etiquetaEstado);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);


        comboTipo.addActionListener(e -> actualizarTabla());
        botonBuscar.addActionListener(e -> buscarPorId());
        botonRecargar.addActionListener(e -> recargarArchivo());

        actualizarTabla();
    }

    //Se limpia la tabla, despues se obtiene las entidades segun el filtro elegido.
    private void actualizarTabla() {
        // setRowCount(0) vacia las filas actuales antes de repoblar.
        modeloTabla.setRowCount(0);
        String seleccion = (String) comboTipo.getSelectedItem();

        List<Registrable> lista = switch (seleccion) {
            case "Cliente" -> List.copyOf(gestor.filtrarPorTipo(Cliente.class));
            case "Guia" -> List.copyOf(gestor.filtrarPorTipo(Guia.class));
            case "Vehiculo" -> List.copyOf(gestor.filtrarPorTipo(Vehiculo.class));
            case "Colaborador" -> List.copyOf(gestor.filtrarPorTipo(Colaborador.class));
            case "Paquete" -> List.copyOf(gestor.filtrarPorTipo(PaqueteTuristico.class));
            case "Reserva" -> List.copyOf(gestor.filtrarPorTipo(Reserva.class));
            default -> gestor.listar();
        };

        for (Registrable r : lista) {
            modeloTabla.addRow(new Object[]{tipoDe(r), r.getId(), r.resumen()});
        }
        etiquetaEstado.setText("Mostrando " + lista.size() + " de " + gestor.cantidad() + " entidades");
    }

    //Se busca el ID ingresado
    private void buscarPorId() {
        String id = campoBusqueda.getText().trim();
        if (id.isEmpty()) {
            actualizarTabla();
            return;
        }

        Optional<Registrable> encontrada = gestor.buscarPorId(id);
        modeloTabla.setRowCount(0);
        if (encontrada.isPresent()) {
            Registrable r = encontrada.get();
            modeloTabla.addRow(new Object[]{tipoDe(r), r.getId(), r.resumen()});
            etiquetaEstado.setText("Resultado para " + id);
        } else {
            etiquetaEstado.setText("No se encontro: " + id);
        }
    }

    //Se limpia memoria, se relee entidades.txt y muestra cuadros de advertencia/error si hubo fallos.
    private void recargarArchivo() {
        gestor.limpiar();
        try {
            List<String> errores = cargador.cargarDesdeArchivo(rutaArchivo, gestor);
            comboTipo.setSelectedItem("Todos");
            actualizarTabla();

            if (!errores.isEmpty()) {
                // JOptionPane.showMessageDialog abre un dialogo modal con los errores acumulados por linea.
                JOptionPane.showMessageDialog(
                        this,
                        String.join("\n", errores),
                        "Errores al cargar",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error al leer archivo",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    //Se identifica la clase concreta de Registrable con instanceof y se devuelve su etiqueta legible.
    private String tipoDe(Registrable r) {
        if (r instanceof Cliente) return "Cliente";
        if (r instanceof Guia) return "Guia";
        if (r instanceof Vehiculo) return "Vehiculo";
        if (r instanceof Colaborador) return "Colaborador";
        if (r instanceof PaqueteTuristico) return "Paquete";
        if (r instanceof Reserva) return "Reserva";
        return r.getClass().getSimpleName();
    }
}