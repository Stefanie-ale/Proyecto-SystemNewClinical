package GUI;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import INFRAESTRUCTURE.RoundedPanel;
import CONTROLADOR.DoctorController;
import CONTROLADOR.PacienteController;
import CONTROLADOR.SystemController;
import GUI.PanelsDoctor.VentanaDoctor;
import GUI.PanelsPaciente.PacienteDashboard;
import INFRAESTRUCTURE.AppStyle;
import MODEL.Paciente;
import MODEL.Rol;
import MODEL.Usuario;
import TDAS.ABBpacientes;

 
public class Login_Inicio extends JFrame {
 
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private SystemController controller;
    private ABBpacientes arbolCentral;


    private static final String RUTA_FONDO = "Proyecto-SystemNewClinical\\src\\Resources\\pingi.png";
    private static final String FRASE = "\"Cuidar bien empieza por organizar sistemas de bien.\"";
 
    public Login_Inicio(SystemController controller) {
        this.controller = controller;
        this.arbolCentral= controller.getArbolCentral();
        System.out.println("ID controlador en LOGIN: " + System.identityHashCode(this.controller));
 
        setTitle("System New Clinical - Iniciar Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setResizable(true);
 
        BackgroundPanel fondo = new BackgroundPanel(RUTA_FONDO, AppStyle.getAzulOscuro());
        fondo.setLayout(new BorderLayout(0, 20));
        fondo.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        setContentPane(fondo);
 
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.add(buildTarjetaLogin());
        fondo.add(centro, BorderLayout.CENTER);
 
        fondo.add(buildFrase(), BorderLayout.SOUTH);
    }
 
    
    private JPanel buildTarjetaLogin() {
        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 20, withAlpha(AppStyle.getBlanco(), 240));
        card.setBorder(BorderFactory.createEmptyBorder(32, 40, 32, 40));
        card.setPreferredSize(new Dimension(380, 340));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 6, 0);
        int row = 0;
 
        JLabel titulo = new JLabel("Bienvenido/a");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 22));
        titulo.setForeground(AppStyle.getAzulOscuro());
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 2, 0);
        card.add(titulo, gbc);
 
        JLabel subtitulo = new JLabel("Ingresa tus credenciales para continuar");
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getAzulOscuro2());
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 22, 0);
        card.add(subtitulo, gbc);
        gbc.insets = new Insets(0, 0, 6, 0);
 
        JLabel lblUsuario = fieldLabel("Usuario");
        gbc.gridy = row++;
        card.add(lblUsuario, gbc);
 
        txtUsuario = new JTextField(15);
        styleField(txtUsuario);
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(txtUsuario, gbc);
        gbc.insets = new Insets(0, 0, 6, 0);
 
        JLabel lblPassword = fieldLabel("Contraseña");
        gbc.gridy = row++;
        card.add(lblPassword, gbc);
 
        txtPassword = new JPasswordField(15);
        styleField(txtPassword);
        gbc.gridy = row++;
        gbc.insets = new Insets(0, 0, 24, 0);
        card.add(txtPassword, gbc);
        gbc.insets = new Insets(0, 0, 6, 0);
 
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setFont(new Font("Century Gothic", Font.BOLD, 14));
        btnIngresar.setBackground(AppStyle.getAzulOscuro());
        btnIngresar.setForeground(AppStyle.getBlanco());
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBorder(BorderFactory.createEmptyBorder(11, 0, 11, 0));
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIngresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnIngresar.setBackground(AppStyle.getAzulOscuro2());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnIngresar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        gbc.gridy = row++;
        card.add(btnIngresar, gbc);
 
        btnIngresar.addActionListener(e -> validarAcceso());
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) validarAcceso();
            }
        });
 
        return card;
    }
 
    private JLabel fieldLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Century Gothic", Font.BOLD, 12));
        label.setForeground(AppStyle.getAzulOscuro());
        return label;
    }
 
    private void styleField(JTextField field) {
        field.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 36));
        field.setBackground(AppStyle.getRosaClaro());
        field.setForeground(AppStyle.getAzulOscuro());
        field.setCaretColor(AppStyle.getAzulOscuro());
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
    }
 

    private JPanel buildFrase() {
        RoundedPanel panel = new RoundedPanel(new BorderLayout(), 16, withAlpha(AppStyle.getAzulOscuro(), 210));
        panel.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
 
        JLabel lblFrase = new JLabel(FRASE, SwingConstants.CENTER);
        lblFrase.setFont(new Font("Century Gothic", Font.ITALIC, 14));
        lblFrase.setForeground(AppStyle.getRosaClaro());
 
        panel.add(lblFrase, BorderLayout.CENTER);
        return panel;
    }
 
   private void validarAcceso() {
    String user = txtUsuario.getText();
    String pass = new String(txtPassword.getPassword());

    
    Usuario usuarioAutenticado = controller.validarLogin(user, pass);

    if (usuarioAutenticado != null) {
        // Las credenciales son correctas, ahora manejamos la navegación
        SystemController sistemaUnico = SystemController.getInstance();

        if (usuarioAutenticado.getRol() == Rol.ADMINISTRADOR) {
            this.dispose();
            SwingUtilities.invokeLater(() -> new VentanaAdmin(sistemaUnico).setVisible(true));
        } 
        else if (usuarioAutenticado.getRol() == Rol.MEDICO) {
            this.dispose();
            DoctorController docCtrl = DoctorController.getInstance(sistemaUnico);
            SwingUtilities.invokeLater(() -> new VentanaDoctor(docCtrl, usuarioAutenticado, sistemaUnico).setVisible(true));
        } 
        if (usuarioAutenticado.getRol() == Rol.PACIENTE) { 
            PacienteController paciente = PacienteController.getInstance(sistemaUnico);
            SwingUtilities.invokeLater(() -> new PacienteDashboard(usuarioAutenticado,paciente,sistemaUnico).setVisible(true));
        }  
    } else {
        JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
    }
}


    private static Color withAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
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
                // Overlay azul oscuro semitransparente para que la tarjeta resalte
                g2.setColor(new Color(0x1B, 0x2A, 0x4A, 120));
                g2.fillRect(0, 0, getWidth(), getHeight());
            } else {
                // Respaldo: degradado azul oscuro -> rosa suave si no hay imagen
                GradientPaint gradiente = new GradientPaint(
                        0, 0, colorRespaldo,
                        getWidth(), getHeight(), new Color(0xE8, 0x5C, 0x8A));
                g2.setPaint(gradiente);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
            g2.dispose();
        }
    }
}
 

