package GUI;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import CONTROLADOR.SystemController;
import INFRAESTRUCTURE.AppException;
import INFRAESTRUCTURE.AppStyle;
import GUI.Componentes.SelectorFecha;
import INFRAESTRUCTURE.RoundedPanel;

public class VentanaRegistroPaciente extends JDialog {
    private SystemController controlador;

    private JTextField txtCedula = new JTextField(10);
    private JTextField txtNombre = new JTextField(15);
    private SelectorFecha selectorFechaNacimiento = new SelectorFecha();
    private JTextField txtTelefono = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);
    private JTextField txtDireccion = new JTextField(15);
    private JTextField txtFoto = new JTextField(15);

    public VentanaRegistroPaciente(SystemController controlador) {
        this.controlador = controlador;
        setTitle("Registrar Nuevo Paciente");

        JPanel panelprincipal = new JPanel(new BorderLayout(0, 18));
        panelprincipal.setBackground(AppStyle.getRosaClaro());
        panelprincipal.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        setContentPane(panelprincipal);

        panelprincipal.add(buildHeader(), BorderLayout.NORTH);
        panelprincipal.add(buildFormularioCard(), BorderLayout.CENTER);
        panelprincipal.add(buildFooter(), BorderLayout.SOUTH);

        setSize(820, 640);
        setLocationRelativeTo(null);
    }

    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(20, 0), 18, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel lblImagen;
        try {
            ImageIcon icono = new ImageIcon("Proyecto-SystemNewClinical\\src\\Resources\\logo.png");
            Image imgRedimensionada = icono.getImage().getScaledInstance(120, 90, Image.SCALE_SMOOTH);
            lblImagen = new JLabel(new ImageIcon(imgRedimensionada));
        } catch (Exception ex) {
            lblImagen = new JLabel();
        }
        lblImagen.setPreferredSize(new Dimension(120, 90));
        lblImagen.setHorizontalAlignment(JLabel.CENTER);
        lblImagen.setOpaque(true);
        lblImagen.setBackground(AppStyle.getBlanco());
        lblImagen.setBorder(new LineBorder(AppStyle.getRosa(), 2, true));
        header.add(lblImagen, BorderLayout.WEST);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        JLabel titulo = new JLabel("System New Clinical");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 22));
        titulo.setForeground(AppStyle.getBlanco());

        JLabel subtitulo = new JLabel("Registrar nuevo paciente");
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        subtitulo.setForeground(AppStyle.getRosaClaro2());

        JPanel linea = new JPanel();
        linea.setBackground(AppStyle.getRosa());
        linea.setMaximumSize(new Dimension(46, 3));
        linea.setPreferredSize(new Dimension(46, 3));
        linea.setAlignmentX(Component.LEFT_ALIGNMENT);

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(linea);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        header.add(textos, BorderLayout.CENTER);
        return header;
    }

    private JScrollPane buildFormularioCard() {
        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(22, 26, 22, 26)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        row = AppStyle.addTwoFields(card, gbc, row, "Cédula", txtCedula, "FechaNacimiento", selectorFechaNacimiento);
        row = AppStyle.addFullField(card, gbc, row, "Nombre completo", txtNombre);
        row = AppStyle.addTwoFields(card, gbc, row, "Teléfono", txtTelefono, "Email", txtEmail);
        row = AppStyle.addFullField(card, gbc, row, "Dirección", txtDireccion);
        row = AppStyle.addFullField(card, gbc, row, "FotoPaciente", txtFoto);

        JScrollPane scroll = new JScrollPane(card);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(AppStyle.getRosaClaro());
        scroll.setBackground(AppStyle.getRosaClaro());
        scroll.getVerticalScrollBar().setUnitIncrement(14);
        return scroll;
    }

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

        JButton btnGuardar = new JButton("Guardar paciente");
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
        btnGuardar.addActionListener(e -> guardar());

        footer.add(btnCancelar);
        footer.add(btnGuardar);
        return footer;
    }

    private void guardar() {
        LocalDate fechaNacimiento = selectorFechaNacimiento.getFecha();
        if (fechaNacimiento == null) {
            JOptionPane.showMessageDialog(this, "Selecciona la fecha de nacimiento antes de guardar.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

            // Validar otros campos obligatorios (nombre, cédula, etc.)
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (txtCedula.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La cédula es obligatoria.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String mensaje = controlador.registrarPacienteEnSistema(
                txtCedula.getText(),
                txtNombre.getText(),
                fechaNacimiento,
                txtTelefono.getText(),
                txtEmail.getText(),
                txtDireccion.getText(),
                txtFoto.getText()
            );

            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (AppException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al registrar",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}