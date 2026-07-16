package GUI;
 
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import CONTROLADOR.SystemController;
import INFRAESTRUCTURE.AppStyle;

public class VentanaAdmin extends JFrame {
 
    private SystemController controller;
 
    private JButton btnRegistrarPaciente;
    private JButton btnRegistrarDoctor;
    private JButton btnVerReportes;
    private JButton btnVerListaPacientes;
    private JButton btnVerListaDoctoresEspecialidad;
    private JButton btnAgendarTurno; 
    private JButton btnSalir;
  
    // Rutas de imágenes 
 
    private static final String RUTA_FONDO      = "Proyecto-SystemNewClinical\\src\\Resources\\imagenAdmin.png";
    private static final String RUTA_BIENVENIDA = "Proyecto-SystemNewClinical\\src\\Resources\\buho.png";
 
    public VentanaAdmin(SystemController controller) {
        this.controller = controller;
 
        setTitle("System New Clinical - Panel Admin");
        setSize(980, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
 
        BackgroundPanel fondo = new BackgroundPanel(RUTA_FONDO, AppStyle.getAzulOscuro());
        fondo.setLayout(new BorderLayout(0, 24));
        fondo.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        setContentPane(fondo);
 
        fondo.add(buildTopBar(), BorderLayout.NORTH);
        fondo.add(buildSidebarOpciones(), BorderLayout.EAST);
        fondo.add(buildBienvenida(), BorderLayout.SOUTH);
    }
 
    // ---------------- Barra superior con el nombre del sistema ----------------
    private JPanel buildTopBar() {
        RoundedPanel top = new RoundedPanel(new BorderLayout(), 16, withAlpha(AppStyle.getAzulOscuro(), 230));
        top.setBorder(BorderFactory.createEmptyBorder(14, 22, 14, 22));
 
        JLabel titulo = new JLabel("Panel de administración");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(AppStyle.getBlanco());
 
        JLabel subtitulo = new JLabel("System New Clinical · IESS Ecuador");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getRosaClaro2());
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        textos.add(titulo);
        textos.add(subtitulo);
 
        top.add(textos, BorderLayout.WEST);
        return top;
    }
 
    // ---------------- Panel lateral con las opciones (botones) ----------------
    private JPanel buildSidebarOpciones() {
        RoundedPanel sidebar = new RoundedPanel(new GridBagLayout(), 18, withAlpha(AppStyle.getBlanco(), 235));
        sidebar.setBorder(BorderFactory.createEmptyBorder(24, 22, 24, 22));
        sidebar.setPreferredSize(new Dimension(300, 0));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 14, 0);
        int row = 0;
 
        JLabel lblSeccion = new JLabel("Opciones");
        lblSeccion.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblSeccion.setForeground(AppStyle.getAzulOscuro());
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 16, 0);
        sidebar.add(lblSeccion, gbc);
        gbc.insets = new Insets(0, 0, 14, 0);
 
        btnRegistrarPaciente = crearBotonOpcion("Registrar paciente");
        btnRegistrarDoctor = crearBotonOpcion("Registrar doctor");
        btnVerListaPacientes = crearBotonOpcion("Ver lista de pacientes");
        btnAgendarTurno = crearBotonOpcion("Agendar / Gestionar turnos");  
        btnVerListaDoctoresEspecialidad = crearBotonOpcion("Ver doctores por especialidad");
        btnVerReportes = crearBotonOpcion("Ver reportes");
        btnSalir= crearBotonOpcion("Salir de sesión");
        JButton[] botones = {
            btnRegistrarPaciente, btnRegistrarDoctor, btnVerListaPacientes,btnVerListaDoctoresEspecialidad,
            btnAgendarTurno, btnVerReportes, btnSalir
        };
        for (JButton b : botones) {
            gbc.gridy = row++;
            sidebar.add(b, gbc);
        }
 
        // Empuja todo hacia arriba
        gbc.gridy = row;
        gbc.weighty = 1;
        sidebar.add(Box.createVerticalGlue(), gbc);
 
        conectarAcciones();
 
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        wrapper.add(sidebar, BorderLayout.CENTER);
        return wrapper;
    }
 
    private JButton crearBotonOpcion(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(AppStyle.getAzulOscuro());
        btn.setBackground(AppStyle.getRosaClaro());
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
 
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(AppStyle.getRosaClaro());
                btn.setForeground(AppStyle.getBlanco());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(AppStyle.getRosaClaro());
                btn.setForeground(AppStyle.getAzulOscuro());
            }
        });
        return btn;
    }
 
    // ---------------- Banner de bienvenida (imagen + texto) ----------------
    private JPanel buildBienvenida() {
        RoundedPanel banner = new RoundedPanel(new BorderLayout(20, 0), 18, withAlpha(AppStyle.getAzulOscuro(), 235));
        banner.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));
        banner.setPreferredSize(new Dimension(0, 120));
 
        JLabel lblImagen;
        try {
            ImageIcon icono = new ImageIcon(RUTA_BIENVENIDA);
            Image img = icono.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);
            lblImagen = new JLabel(new ImageIcon(img));
        } catch (Exception ex) {
            lblImagen = new JLabel();
        }
        lblImagen.setPreferredSize(new Dimension(100, 80));
        lblImagen.setOpaque(true);
        lblImagen.setBackground(AppStyle.getBlanco());
        lblImagen.setBorder(new LineBorder(AppStyle.getRosaClaro(), 2, true));
        lblImagen.setHorizontalAlignment(JLabel.CENTER);
        banner.add(lblImagen, BorderLayout.WEST);
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
 
        JLabel bienvenido = new JLabel("Bienvenido/a, administrador");
        bienvenido.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bienvenido.setForeground(AppStyle.getBlanco());
        bienvenido.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JLabel mensaje = new JLabel("Gestiona pacientes, doctores y reportes desde un solo lugar.");
        mensaje.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mensaje.setForeground(AppStyle.getRosaClaro2());
        mensaje.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        textos.add(Box.createVerticalGlue());
        textos.add(bienvenido);
        textos.add(Box.createVerticalStrut(6));
        textos.add(mensaje);
        textos.add(Box.createVerticalGlue());
 
        banner.add(textos, BorderLayout.CENTER);
        return banner;
    }
 
    // ---------------- Conectar botones a las acciones originales ----------------
    private void conectarAcciones() {
        btnRegistrarPaciente.addActionListener(e -> {
            VentanaRegistroPaciente v = new VentanaRegistroPaciente(this.controller);
            v.setVisible(true);
        });
 
        btnRegistrarDoctor.addActionListener(e -> {
            VentanaRegistroDoctor v = new VentanaRegistroDoctor(this.controller);
            v.setVisible(true);
        });
 
        btnVerListaPacientes.addActionListener(e -> {
            VentanaListarPacientes v = new VentanaListarPacientes(this.controller);
            v.setVisible(true);
        });
 
       btnAgendarTurno.addActionListener(e -> {
             VentanaAgendarTurno v = new VentanaAgendarTurno(this.controller);
                 v.setVisible(true);
});
        btnVerListaDoctoresEspecialidad.addActionListener(e -> {
        VentanaListarDoctores v = new VentanaListarDoctores(this.controller);
            v.setVisible(true);
        });
       
        btnVerReportes.addActionListener(e -> {
            VentanaReporteDesempeno v = new VentanaReporteDesempeno(this.controller);
            v.setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            cerrarSesion();
        });
        
        }
    
        private void cerrarSesion() {
            // 1. Preguntar si realmente quiere salir (opcional pero recomendado)
            int confirmacion = JOptionPane.showConfirmDialog(this, 
                    "¿Está seguro que desea cerrar sesión?", "Confirmar", 
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                // 2. Cerramos la ventana actual
                this.dispose();

                // 3. Volvemos a mostrar el login
                // Necesitas pasarle una instancia nueva del controlador al login
                Login_Inicio login = new Login_Inicio(new SystemController());
                login.setVisible(true);
            }
        }


    private static Color withAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }
 
    // ---------------- Panel con esquinas redondeadas (soporta transparencia) ----------------
    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bgColor;
 
        public RoundedPanel(LayoutManager layout, int radius, Color bgColor) {
            super(layout);
            this.radius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }
 
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }
 
    // ---------------- Panel con imagen de fondo (con color de respaldo si no la encuentra) ----------------
    private static class BackgroundPanel extends JPanel {
        private Image imagenFondo;
        private final Color colorRespaldo;
 
        public BackgroundPanel(String ruta, Color colorRespaldo) {
            this.colorRespaldo = colorRespaldo;
            try {
                ImageIcon icono = new ImageIcon(ruta);
                if (icono.getIconWidth() > 0) {
                    imagenFondo = icono.getImage();
                }
            } catch (Exception ex) {
                imagenFondo = null;
            }
        }
 
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            if (imagenFondo != null) {
                g2.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
                // Overlay oscuro semitransparente para que el texto/tarjetas resalten
                g2.setColor(new Color(0, 0, 0, 60));
                g2.fillRect(0, 0, getWidth(), getHeight());
            } else {
                g2.setColor(colorRespaldo);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
            g2.dispose();
        }
    }
}
