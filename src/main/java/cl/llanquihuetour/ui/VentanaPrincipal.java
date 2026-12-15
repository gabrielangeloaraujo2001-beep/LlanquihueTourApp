

package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Vehiculo;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;


public class VentanaPrincipal extends JFrame {

    //Aqui mantenemos la memoria de la lista polimorfica
    private final GestorEntidades gestor = new GestorEntidades();

    //Componentes Swings
    private final JComboBox<String> comboTipo;
    private final JTextField txtId;
    private final JTextField txtNombre;
    private final JTextField txtExtra1;
    private final JTextField txtExtra2;
    private final JCheckBox chkActivo;
    private final JLabel lblExtra1;
    private final JLabel lblExtra2;
    private final JTextArea areaSalida;

    //Constructor de la interfaz
    public VentanaPrincipal() {
        //Definimos titulo,tamaño,centrado de pantalla,boton x y dividar la ventana en 3 zonas
        setTitle("LlanquihueTourApp - Gestión Operativa (Semana 8)");
        setSize(720, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        //Carga de 1 ejemplo por tipo de entidad
        cargarDatosIniciales();

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 6, 6));

        comboTipo = new JComboBox<>(new String[]{
            "Guía Turístico",
            "Vehículo",
            "Colaborador Externo"
        });
        
        txtId = new JTextField();
        txtNombre = new JTextField();
        lblExtra1 = new JLabel("Especialidad:");
        txtExtra1 = new JTextField();
        lblExtra2 = new JLabel("Años de experiencia:");
        txtExtra2 = new JTextField();
        chkActivo = new JCheckBox("Activo / Disponible", true);

        //Zona superior de la interfaz
        panelFormulario.add(new JLabel("Tipo de entidad:"));
        panelFormulario.add(comboTipo);
        panelFormulario.add(new JLabel("ID / Código:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre / Unidad:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(lblExtra1);
        panelFormulario.add(txtExtra1);
        panelFormulario.add(lblExtra2);
        panelFormulario.add(txtExtra2);
        panelFormulario.add(new JLabel("Estado:"));
        panelFormulario.add(chkActivo);

        //Zona central de la interfaz
        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setText(gestor.analizarPorTipo());
        JScrollPane scroll = new JScrollPane(areaSalida);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton btnAgregar = new JButton("Agregar Entidad");
        JButton btnResumen = new JButton("Ver Resumen");
        JButton btnAnalisis = new JButton("Ver Análisis (instanceof)");
        JButton btnLimpiar = new JButton("Limpiar Campos");

        //Zona inferior de la interfaz
        panelBotones.add(btnAgregar);
        panelBotones.add(btnResumen);
        panelBotones.add(btnAnalisis);
        panelBotones.add(btnLimpiar);

        add(panelFormulario, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        //Conectamos las funciones
        comboTipo.addActionListener(e -> actualizarEtiquetasExtra());
        btnAgregar.addActionListener(e -> agregarEntidadDesdeFormulario());
        btnResumen.addActionListener(e -> areaSalida.setText(gestor.listarResumenes()));
        btnAnalisis.addActionListener(e -> areaSalida.setText(gestor.analizarPorTipo()));
        btnLimpiar.addActionListener(e -> limpiarCampos());

        actualizarEtiquetasExtra();
    }
    //Fin del constructor
    
    //Los 3 ejemplos iniciales
    private void cargarDatosIniciales() {
        gestor.agregarEntidad(new GuiaTuristico("G-01", "Alicia Sanchez", true, "Exploracion Volcán Osorno", 4));
        gestor.agregarEntidad(new Vehiculo("V-01", "Bus Llanquihue", true, "LWHP-84", 20));
        gestor.agregarEntidad(new ColaboradorExterno("C-01", "Rutas para bicicleta", true, "Actividades deportivas", "Frutillar"));
    }

    //Mira lo opcion elegida y cambia al texto correspondiente
    private void actualizarEtiquetasExtra() {
        String tipo = (String) comboTipo.getSelectedItem();
        if ("Vehículo".equals(tipo)) {
            lblExtra1.setText("Patente:");
            lblExtra2.setText("Capacidad pasajeros:");
        } else if ("Colaborador Externo".equals(tipo)) {
            lblExtra1.setText("Tipo de servicio:");
            lblExtra2.setText("Sector / Localidad:");
        } else {
            lblExtra1.setText("Especialidad:");
            lblExtra2.setText("Años de experiencia:");
        }
    }

    //Se lee texto y se recorta lo sobrante con trim
    private void agregarEntidadDesdeFormulario() {
        String tipo = (String) comboTipo.getSelectedItem();
        String id = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String extra1 = txtExtra1.getText().trim();
        String extra2 = txtExtra2.getText().trim();
        boolean activo = chkActivo.isSelected();

        //Chequea si los cuadros estan vacios y si lo estan devuelve mensaje
        if (id.isEmpty() || nombre.isEmpty() || extra1.isEmpty() || extra2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos antes de agregar.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        //Se devuelve mensaje en cada caso donde se introduzca un dato no aceptado
        if ("Guía Turístico".equals(tipo)) {
            try {
                int anios = Integer.parseInt(extra2);
                if (anios < 0) {
                    JOptionPane.showMessageDialog(this, "Los años de experiencia no pueden ser negativos.");
                    return;
                }
                gestor.agregarEntidad(new GuiaTuristico(id, nombre, activo, extra1, anios));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido en años de experiencia.");
                return;
            }
        } else if ("Vehículo".equals(tipo)) {
            try {
                int capacidad = Integer.parseInt(extra2);
                if (capacidad <= 0) {
                    JOptionPane.showMessageDialog(this, "La capacidad debe ser mayor a 0.");
                    return;
                }
                gestor.agregarEntidad(new Vehiculo(id, nombre, activo, extra1, capacidad));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido en capacidad de pasajeros.");
                return;
            }
        } else {
            gestor.agregarEntidad(new ColaboradorExterno(id, nombre, activo, extra1, extra2));
        }
        //Se actualiza areaSalida con el nuevo analisis y se devuelve mensaje
        areaSalida.setText(gestor.analizarPorTipo());
        limpiarCampos();
        JOptionPane.showMessageDialog(this, "Registro agregado correctamente.");
    }

    //Deja en blanco los cuadros y deja marcado el chkActivo en true
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtExtra1.setText("");
        txtExtra2.setText("");
        chkActivo.setSelected(true);
    }

    //Punto de entrada
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
