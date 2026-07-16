
package GUI.PanelsDoctor;
 
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import CONTROLADOR.DoctorController;
import INFRAESTRUCTURE.AppStyle;
import MODEL.Doctor;
import MODEL.Paciente;
 
public class VentanaAtenderPacientes extends JFrame {
    private DoctorController controller;
    private Doctor doctorActual;
    private Paciente pacienteActual; // Paciente que se está atendiendo actualmente
 
    // Componentes visuales
    private JButton btnAtenderSiguiente;
    private JButton btnFinalizarAtencion;
    private JLabel lblStatusCola;
    private JLabel lblNombrePaciente;
    private JLabel lblCedulaPaciente;
    private JLabel lblEdadPaciente;
    private JLabel lblMotivoPaciente;
    private JTextArea areaDiagnostico;
    private JTextArea areaReceta;
    private JTextArea areaProximaConsulta;
 
    public VentanaAtenderPacientes(DoctorController controller, Doctor doc) {
        this.controller = controller;
        this.doctorActual = doc;
        this.controller.setDoctorLogueado(doc);
 
        setTitle("Módulo de Atención de Pacientes - Triaje");
        setSize(650, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppStyle.getGrisClaro());
 
        // ---------- Panel Superior: estado + datos del paciente ----------
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.setBackground(AppStyle.getGrisClaro());
        panelSuperior.setBorder(new EmptyBorder(10, 15, 10, 15));
 
        lblStatusCola = new JLabel("Presione el botón para procesar el turno de mayor urgencia.");
        lblStatusCola.setFont(new Font("Century Gothic", Font.BOLD, 13));
        lblStatusCola.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JPanel panelDatosPaciente = new JPanel(new GridLayout(4, 1, 2, 2));
        panelDatosPaciente.setBackground(Color.WHITE);
        panelDatosPaciente.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(AppStyle.getRosa(), 1), "Datos del Paciente",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Century Gothic", Font.BOLD, 12), AppStyle.getAzulOscuro()));
 
        lblNombrePaciente = new JLabel("Nombre: -");
        lblCedulaPaciente = new JLabel("Cédula: -");
        lblEdadPaciente = new JLabel("FechaNacimiento: -");
        lblMotivoPaciente = new JLabel("Motivo de consulta: -");
        for (JLabel l : new JLabel[]{lblNombrePaciente, lblCedulaPaciente, lblEdadPaciente, lblMotivoPaciente}) {
            l.setFont(new Font("Century Gothic", Font.PLAIN, 13));
            l.setBorder(new EmptyBorder(2, 8, 2, 8));
            panelDatosPaciente.add(l);
        }
 
        panelSuperior.add(lblStatusCola);
        panelSuperior.add(Box.createVerticalStrut(10));
        panelSuperior.add(panelDatosPaciente);
 
        // ---------- Panel Central: formulario de atención ----------
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
        panelFormulario.setBackground(AppStyle.getGrisClaro());
        panelFormulario.setBorder(new EmptyBorder(0, 15, 10, 15));
 
        areaDiagnostico = crearAreaTexto();
        areaReceta = crearAreaTexto();
        areaProximaConsulta = crearAreaTexto();
 
        panelFormulario.add(crearSeccion("Diagnóstico", areaDiagnostico));
        panelFormulario.add(Box.createVerticalStrut(10));
        panelFormulario.add(crearSeccion("Receta médica / Tratamiento", areaReceta));
        panelFormulario.add(Box.createVerticalStrut(10));
        panelFormulario.add(crearSeccion("Próxima consulta (fecha / indicaciones)", areaProximaConsulta));
 
        JScrollPane scrollFormulario = new JScrollPane(panelFormulario);
        scrollFormulario.setBorder(null);
        scrollFormulario.getVerticalScrollBar().setUnitIncrement(16);
 
        // ---------- Panel Inferior: botones de acción ----------
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelInferior.setBackground(AppStyle.getGrisClaro());
 
        btnAtenderSiguiente = new JButton("Atender Siguiente Paciente");
        estilizarBoton(btnAtenderSiguiente, AppStyle.getAzulOscuro());
 
        btnFinalizarAtencion = new JButton("Guardar y Finalizar Atención");
        estilizarBoton(btnFinalizarAtencion, AppStyle.getRosa().darker());
        btnFinalizarAtencion.setEnabled(false); // Se habilita solo cuando hay paciente activo
 
        panelInferior.add(btnAtenderSiguiente);
        panelInferior.add(btnFinalizarAtencion);
 
        // Agregar todo al JFrame
        add(panelSuperior, BorderLayout.NORTH);
        add(scrollFormulario, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
 
        conectarAcciones();
    }
 
    private JTextArea crearAreaTexto() {
        JTextArea area = new JTextArea(4, 20);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        area.setMargin(new Insets(8, 8, 8, 8));
        area.setEnabled(false); // Se habilita solo cuando hay paciente en atención
        return area;
    }
 
    private JPanel crearSeccion(String titulo, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AppStyle.getGrisClaro());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(AppStyle.getAzulOscuro(), 1), titulo,
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Century Gothic", Font.BOLD, 12), AppStyle.getAzulOscuro()));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(580, 90));
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }
 
    private void estilizarBoton(JButton btn, Color color) {
        btn.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(230, 40));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
 
    private void conectarAcciones() {
        btnAtenderSiguiente.addActionListener(e -> atenderSiguientePaciente());
        btnFinalizarAtencion.addActionListener(e -> finalizarAtencionActual());
    }
 
    private void atenderSiguientePaciente() {
        if (controller.getColaCentral().estaVacia()) {
            JOptionPane.showMessageDialog(this,
                    "No hay pacientes en la cola de espera de turnos.",
                    "Cola Vacía",
                    JOptionPane.INFORMATION_MESSAGE);
            lblStatusCola.setText("Estado: No hay pacientes en espera.");
            return;
        }
 
        // Este método ya extrae al paciente de la ColaPrioridad y marca el turno como en atención
        Paciente p = controller.procesarAtencionPaciente(this.doctorActual);
 
        if (p == null) {
            JOptionPane.showMessageDialog(this, "No hay más pacientes en espera.");
            lblStatusCola.setText("Estado: Cola vacía.");
            return;
        }
 
        this.pacienteActual = p;
 
        // Mostrar datos del paciente
        lblNombrePaciente.setText("Nombre: " + (p.getNombre() != null ? p.getNombre() : "Sin nombre"));
        lblCedulaPaciente.setText("Cédula: " + p.getCedula());
        lblEdadPaciente.setText("Edad: " + p.getFechadeNacimiento());
        lblMotivoPaciente.setText("Motivo de consulta: " + p.getMotivoConsulta());
 
        // Limpiar y habilitar el formulario para el nuevo paciente
        areaDiagnostico.setText("");
        areaReceta.setText("");
        areaProximaConsulta.setText("");
        areaDiagnostico.setEnabled(true);
        areaReceta.setEnabled(true);
        areaProximaConsulta.setEnabled(true);
        areaDiagnostico.requestFocus();
 
        btnFinalizarAtencion.setEnabled(true);
        btnAtenderSiguiente.setEnabled(false); // Evita sacar otro turno sin cerrar el actual
 
        lblStatusCola.setText("Estado: Atendiendo a " + p.getNombre() + ". Complete el formulario.");
    }
 
    private void finalizarAtencionActual() {
        if (pacienteActual == null) {
            return;
        }
 
        String diagnostico = areaDiagnostico.getText().trim();
        String receta = areaReceta.getText().trim();
        String proximaConsulta = areaProximaConsulta.getText().trim();
 
        if (diagnostico.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El diagnóstico es obligatorio para finalizar la atención.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
 

        controller.registrarDetalleAtencion(pacienteActual, diagnostico, receta, proximaConsulta);
 
        JOptionPane.showMessageDialog(this,
                "Atención finalizada y registrada en el historial de " + pacienteActual.getNombre() + ".",
                "Atención completada",
                JOptionPane.INFORMATION_MESSAGE);
 
        // Resetear formulario para el siguiente turno
        pacienteActual = null;
        lblNombrePaciente.setText("Nombre: -");
        lblCedulaPaciente.setText("Cédula: -");
        lblEdadPaciente.setText("Edad: -");
        lblMotivoPaciente.setText("Motivo de consulta: -");
 
        areaDiagnostico.setText("");
        areaReceta.setText("");
        areaProximaConsulta.setText("");
        areaDiagnostico.setEnabled(false);
        areaReceta.setEnabled(false);
        areaProximaConsulta.setEnabled(false);
 
        btnFinalizarAtencion.setEnabled(false);
        btnAtenderSiguiente.setEnabled(true);
 
        lblStatusCola.setText("Estado: Último turno finalizado. Listo para el siguiente.");
    }
}