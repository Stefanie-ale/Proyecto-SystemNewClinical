package GUI.PanelsDoctor;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import INFRAESTRUCTURE.RoundedPanel;
import java.awt.image.BufferedImage;

import CONTROLADOR.DoctorController;
import CONTROLADOR.SystemController;
import GUI.Login_Inicio;
import INFRAESTRUCTURE.AppStyle;
import MODEL.Usuario;
import MODEL.Doctor;

public class VentanaDoctor extends JFrame {

    private DoctorController controller;
    private Usuario usuariologueado;
    private SystemController sistema;
    private Doctor doctorlogueado;

    // Componentes de la interfaz
    private JButton btnRAtenderPacientes, btnPacientesAsignados, btnRincondeLectura, btnSalir;
    private JTextArea areaResultados;

    // Ruta de la imagen de fondo (opcional). Si no existe, se usa un degradado como respaldo.
    private static final String RUTA_FONDO = "Proyecto-SystemNewClinical\\src\\Resources\\buho.png";

    
    private JPanel panelContenido;

    public VentanaDoctor(DoctorController controller, Usuario usuariologueado, SystemController sistema) {
        this.controller = controller;
        this.usuariologueado = usuariologueado;
        this.sistema = sistema;
        this.doctorlogueado = usuariologueado.getDoctor();

        setTitle("Panel de Control Médico");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        FondoPanel fondo = new FondoPanel();
        fondo.setLayout(new BorderLayout(16, 16));
        fondo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(fondo);

        fondo.add(buildHeader(), BorderLayout.NORTH);
        fondo.add(buildPanelContenido(), BorderLayout.CENTER);
        fondo.add(buildPanelOpciones(), BorderLayout.EAST);

        conectarAcciones();
    }

    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 18, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Panel de Control Médico");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 20));
        titulo.setForeground(AppStyle.getAmarilloLeve());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("System New Clinical · Dr(a). " + safeNombreDoctor());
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

    private String safeNombreDoctor() {
        try {
            return doctorlogueado.getNombre();
        } catch (Exception e) {
            return "Doctor";
        }
    }

    private JPanel buildPanelContenido() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 14), 18, AppStyle.getRosa());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));

        JLabel tituloCard = new JLabel("Panel de Atención");
        tituloCard.setFont(new Font("Century Gothic", Font.BOLD, 16));
        tituloCard.setForeground(AppStyle.getAzulOscuro());

       

        panelContenido = new JPanel(new BorderLayout());
        panelContenido.setOpaque(false);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        areaResultados.setForeground(AppStyle.getAzulOscuro());
        areaResultados.setBackground(AppStyle.getRosaClaro());
        areaResultados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

         VentanaPacientesAsignados panelPacientes = new VentanaPacientesAsignados(controller, doctorlogueado);
        panelContenido.add(panelPacientes, BorderLayout.CENTER);
        
        card.add(tituloCard, BorderLayout.NORTH);
        card.add(panelContenido, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildPanelOpciones() {
        RoundedPanel menu = new RoundedPanel(new GridBagLayout(), 18, AppStyle.getAzulOscuro());
        menu.setBorder(BorderFactory.createEmptyBorder(24, 18, 24, 18));
        menu.setPreferredSize(new Dimension(260, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 14, 0);
        int row = 0;

        JLabel tituloMenu = new JLabel("Opciones");
        tituloMenu.setFont(new Font("Century Gothic", Font.BOLD, 15));
        tituloMenu.setForeground(AppStyle.getBlanco());
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 4, 20, 0);
        menu.add(tituloMenu, gbc);
        gbc.insets = new Insets(0, 0, 14, 0);

        btnRAtenderPacientes = crearBotonMenu("Atender Paciente Más Grave");
        btnRincondeLectura = crearBotonMenu("Rincón de Lectura");
        btnSalir = crearBotonMenu("Salir del sistema");

        gbc.gridy = row++; menu.add(btnRAtenderPacientes, gbc);
        gbc.gridy = row++; menu.add(btnRincondeLectura, gbc);

        gbc.weighty = 1;
        gbc.gridy = row++;
        menu.add(Box.createVerticalGlue(), gbc);
        gbc.weighty = 0;

        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 0, 0);
        menu.add(btnSalir, gbc);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(menu, BorderLayout.CENTER);
        return wrapper;
    }

    private JButton crearBotonMenu(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Century Gothic", Font.BOLD, 13));
        boton.setForeground(AppStyle.getAzulOscuro());
        boton.setBackground(AppStyle.getRosaClaro());
        boton.setFocusPainted(false);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setIconTextGap(12);
        boton.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(AppStyle.getRosa());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(AppStyle.getRosaClaro());
            }
        });

        return boton;
    }

   
    private void conectarAcciones() {

        btnRAtenderPacientes.addActionListener(e -> {
            VentanaAtenderPacientes v = new VentanaAtenderPacientes(this.controller, this.doctorlogueado);
            v.setVisible(true);
        });

        btnRincondeLectura.addActionListener(e -> {
            VentanaIrconLecturas v = new VentanaIrconLecturas();
            v.setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            cerrarSesion();
        });
    }

    private void cerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea cerrar sesión?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            // 2. Cerramos la ventana actual
            this.dispose();

            // 3. Volvemos a mostrar el login
            Login_Inicio login = new Login_Inicio(new SystemController());
            login.setVisible(true);
        }
    }

      public class FondoPanel extends JPanel {

    private BufferedImage imagenFondo; 

    public FondoPanel() {
        setOpaque(true);
        cargarImagen();
    }

    private void cargarImagen() {
        try {
            File archivo = new File(RUTA_FONDO);
            if (archivo.exists()) {
                imagenFondo = ImageIO.read(archivo);
            }
        } catch (IOException e) {
            imagenFondo = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        if (imagenFondo != null) {
            g2.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), null);
            // Velo suave para que el contenido resalte sobre la imagen
            g2.setColor(new Color(255, 255, 255, 140));
            g2.fillRect(0, 0, getWidth(), getHeight());
        } else {
            GradientPaint degradado = new GradientPaint(
                    0, 0, AppStyle.getRosaClaro(),
                    getWidth(), getHeight(), AppStyle.getRosaClaro2());
            g2.setPaint(degradado);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
        g2.dispose();
    }
}
}