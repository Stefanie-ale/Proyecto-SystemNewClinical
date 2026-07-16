
package GUI;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import CONTROLADOR.SystemController;
import INFRAESTRUCTURE.AppStyle;
 import INFRAESTRUCTURE.RoundedPanel;

public class VentanaRegistroDoctor extends JDialog {
 
    private SystemController controlador;
 
    private JTextField txtId = new JTextField(15);
    private JTextField txtNombre = new JTextField(15);
    private String[] especialidadesCatalogo = {"Cardiología", "Traumatología", "Pediatría", "Dermatología", "Neurología", "Medicina General"};
    private String[] horariosCatalogo = {"08:00-16:00", "09:00-17:00", "10:00-18:00", "08:00-14:00"};
 
    private JComboBox<String> comboEspecialidad = new JComboBox<>(especialidadesCatalogo);
    private JComboBox<String> comboHorario = new JComboBox<>(horariosCatalogo);
 
    public VentanaRegistroDoctor(SystemController controlador) {
        this.controlador = controlador;
 
        setTitle("Registrar Nuevo Doctor");
        setModal(true);
 
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 18));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        setContentPane(panelPrincipal);
 
        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildFormularioCard(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooter(), BorderLayout.SOUTH);
 
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);
    }
 
    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 18, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
 
        JLabel titulo = new JLabel("Registrar nuevo doctor");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 20));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JLabel subtitulo = new JLabel("System New Clinical · IESS Ecuador");
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getRosaClaro2());
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JPanel linea = new JPanel();
        linea.setBackground(AppStyle.getRosa());
        linea.setMaximumSize(new Dimension(46, 3));
        linea.setPreferredSize(new Dimension(46, 3));
        linea.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(linea);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);
 
        header.add(textos, BorderLayout.WEST);
        return header;
    }
 
    // ---------------- Card blanca con el formulario ----------------
    private JPanel buildFormularioCard() {
        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(24, 26, 24, 26)));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;
        int row = 0;
 
        row = AppStyle.addFullField(card, gbc, row, "ID del doctor", txtId);
        row = AppStyle.addFullField(card, gbc, row, "Nombre completo", txtNombre);
 
        card.add(new JLabel("Especialidad:"));
        card.add(comboEspecialidad);
 
        card.add(new JLabel("Horario:"));
        card.add(comboHorario);
 
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }
 
 
    // ---------------- Botones de acción ----------------
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        footer.setBackground(AppStyle.getRosaClaro());
 
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        btnCancelar.setBackground(AppStyle.getBlanco());
        btnCancelar.setForeground(AppStyle.getTextoSuave());
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(9, 22, 9, 22)));
        btnCancelar.addActionListener(e -> dispose());
 
        JButton btnGuardar = new JButton("Guardar doctor");
        btnGuardar.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btnGuardar.setBackground(AppStyle.getAzulOscuro());
        btnGuardar.setForeground(AppStyle.getBlanco());
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        btnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnGuardar.setBackground(AppStyle.getAzulOscuro2());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnGuardar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        btnGuardar.addActionListener(e -> guardarDoctor());
 
        footer.add(btnCancelar);
        footer.add(btnGuardar);
        return footer;
    }
 
    private void guardarDoctor() {
        if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Error: ID y Nombre son obligatorios.");
            return;
        }
 
        String resultado = controlador.registrarDoctor(
                txtId.getText(),
                txtNombre.getText(),
                comboEspecialidad.getSelectedItem().toString(),
                comboHorario.getSelectedItem().toString()
        );
 
        JOptionPane.showMessageDialog(this, resultado);
 
        if (resultado.startsWith("Éxito")) {
            dispose();
        }
    }

}
 