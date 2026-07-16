package GUI.PanelsDoctor;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;

import CONTROLADOR.DoctorController;
import MODEL.Paciente;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;

public class VentanaHistorialPacientes extends JDialog {

    private DoctorController controller;
    private Paciente paciente;

    public VentanaHistorialPacientes(DoctorController controller, Paciente paciente) {
        this.controller = controller;
        this.paciente = paciente;

        setTitle("Ficha Clínica: " + paciente.getNombre());
        setModal(true);
        setSize(760, 540);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 18));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        setContentPane(panelPrincipal);

        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildCuerpo(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooter(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 18, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Ficha clínica");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 20));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel(paciente.getNombre());
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 13));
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

    // ---------------- Cuerpo: foto + datos + historial ----------------
    private JPanel buildCuerpo() {
        JPanel cuerpo = new JPanel(new BorderLayout(18, 0));
        cuerpo.setOpaque(false);

        cuerpo.add(buildTarjetaFoto(), BorderLayout.WEST);

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(buildTarjetaDatos(), BorderLayout.NORTH);
        centro.add(buildTarjetaHistorial(), BorderLayout.CENTER);

        cuerpo.add(centro, BorderLayout.CENTER);
        return cuerpo;
    }

    // ---------------- Tarjeta: foto del paciente ----------------
    private JPanel buildTarjetaFoto() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        card.setPreferredSize(new Dimension(180, 0));

        JLabel lblFoto = new JLabel();
        lblFoto.setHorizontalAlignment(SwingConstants.CENTER);
        lblFoto.setPreferredSize(new Dimension(150, 200));
        lblFoto.setOpaque(true);
        lblFoto.setBackground(AppStyle.getRosaClaro());
        lblFoto.setBorder(BorderFactory.createLineBorder(AppStyle.getRosaClaro2(), 1, true));
        lblFoto.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        lblFoto.setForeground(AppStyle.getTextoSuave());

        cargarFoto(lblFoto);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        wrapper.add(lblFoto);

        card.add(wrapper, BorderLayout.CENTER);
        return card;
    }

    private void cargarFoto(JLabel lblFoto) {
        try {
            String nombreArchivo = paciente.getNombreArchivoFoto();
            File archivo = new File("Proyecto-SystemNewClinical" + File.separator
                    + "src" + File.separator + "Resources" + File.separator + nombreArchivo);

            if (nombreArchivo == null || nombreArchivo.isEmpty() || !archivo.exists()) {
                throw new IllegalStateException("Foto no encontrada");
            }

            ImageIcon icon = new ImageIcon(archivo.getPath());
            Image img = icon.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
            lblFoto.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblFoto.setIcon(null);
            lblFoto.setText("<html><center>Sin foto<br>disponible</center></html>");
        }
    }

    // ---------------- Tarjeta: datos personales ----------------
    private JPanel buildTarjetaDatos() {
        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 20);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel tituloCard = new JLabel("Datos personales");
        tituloCard.setFont(new Font("Century Gothic", Font.BOLD, 14));
        tituloCard.setForeground(AppStyle.getAzulOscuro());
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
        gbc.insets = new Insets(0, 5, 12, 5);
        card.add(tituloCard, gbc);
        gbc.gridwidth = 1;

        int fila = 1;
        agregarDato(card, gbc, 0, fila, "Nombre", paciente.getNombre());
        agregarDato(card, gbc, 2, fila, "Edad", String.valueOf(paciente.getFechadeNacimiento()));
        fila++;
        agregarDato(card, gbc, 0, fila, "Correo", paciente.getEmail());
        agregarDato(card, gbc, 2, fila, "Dirección", paciente.getDireccion());

        return card;
    }

    private void agregarDato(JPanel card, GridBagConstraints gbc, int col, int fila, String etiqueta, String valor) {
        JLabel lblEtiqueta = new JLabel(etiqueta + ":");
        lblEtiqueta.setFont(new Font("Century Gothic", Font.BOLD, 12));
        lblEtiqueta.setForeground(AppStyle.getAzulOscuro());

        JLabel lblValor = new JLabel(valor != null ? valor : "-");
        lblValor.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        lblValor.setForeground(AppStyle.getTextoSuave());

        gbc.insets = new Insets(5, 5, 5, 8);
        gbc.gridx = col; gbc.gridy = fila;
        card.add(lblEtiqueta, gbc);

        gbc.insets = new Insets(5, 0, 5, 20);
        gbc.gridx = col + 1; gbc.gridy = fila;
        card.add(lblValor, gbc);
    }

    // ---------------- Tarjeta: historial médico ----------------
    private JPanel buildTarjetaHistorial() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 10), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));

        JLabel tituloCard = new JLabel("Historial médico (atenciones)");
        tituloCard.setFont(new Font("Century Gothic", Font.BOLD, 14));
        tituloCard.setForeground(AppStyle.getAzulOscuro());

        JTextArea areaHistorial = new JTextArea();
        areaHistorial.setEditable(false);
        areaHistorial.setLineWrap(true);
        areaHistorial.setWrapStyleWord(true);
        areaHistorial.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        areaHistorial.setForeground(AppStyle.getAzulOscuro());
        areaHistorial.setBackground(AppStyle.getRosaClaro());
        areaHistorial.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String historial = paciente.obtenerHistorialFormateado();
        areaHistorial.setText((historial == null || historial.isEmpty())
                ? "Este paciente aún no registra atenciones previas."
                : historial);

        JScrollPane scroll = new JScrollPane(areaHistorial);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));

        card.add(tituloCard, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        footer.setOpaque(false);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btnCerrar.setBackground(AppStyle.getAzulOscuro());
        btnCerrar.setForeground(AppStyle.getBlanco());
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        btnCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro2());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        btnCerrar.addActionListener(e -> dispose());

        footer.add(btnCerrar);
        return footer;
    }
}