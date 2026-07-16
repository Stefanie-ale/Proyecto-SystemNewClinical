package GUI.PanelsPaciente;
import MODEL.Paciente;
import MODEL.Usuario;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.function.IntConsumer;
import CONTROLADOR.PacienteController;
import CONTROLADOR.SystemController;
import GUI.Login_Inicio;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.IconoEstrella;


public class PacienteDashboard extends JFrame {

    private static final String RUTA_IMAGEN_FRANJA = "src/main/resources/img/franja.png";
    private static final int ALTO_FRANJA = 140;

    private Usuario usuariologueado;
    private SystemController sistema;
    private Paciente paciente;
    private PacienteController controller;

    // Componentes de Historial
    private JTextArea areaHistorial;

    // Componentes de Calificación
    private JTextField txtIdTurno;
    private JTextArea txtComentario;

    private int estrellasSeleccionadas = 0; // 0 = ninguna estrella pintada al inicio

    public PacienteDashboard(Usuario logueado, PacienteController controller, SystemController sistema) {
        this.usuariologueado = logueado;
        this.controller = controller;
        this.sistema = sistema;

        this.paciente = sistema.getArbolCentral().buscarPorCedula(logueado.getCedula());

        if (this.paciente == null) {
            JOptionPane.showMessageDialog(this, "Error: No se encontró el registro médico para este usuario.");
            return;
        }

        setTitle("Bienvenido, " + paciente.getNombre());
        setSize(520, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(AppStyle.getRosa());
        setContentPane(contenedor);

        // --- FRANJA SUPERIOR ---
        contenedor.add(crearFranjaSuperior(), BorderLayout.NORTH);

    
        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(AppStyle.getRosa());
        panelContenido.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelContenido.add(crearTarjetaHistorial());
        panelContenido.add(Box.createRigidArea(new Dimension(0, 15)));
        panelContenido.add(crearTarjetaCalificacion());
        panelContenido.add(Box.createRigidArea(new Dimension(0, 15)));
        panelContenido.add(crearBotonSalir());

        JScrollPane scrollPrincipal = new JScrollPane(panelContenido);
        scrollPrincipal.setBorder(null);
        scrollPrincipal.getVerticalScrollBar().setUnitIncrement(16);
        contenedor.add(scrollPrincipal, BorderLayout.CENTER);
    }


    private JPanel crearFranjaSuperior() {
        Image imagenFondo = cargarImagen(RUTA_IMAGEN_FRANJA);

        JPanel franja = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int ancho = getWidth();
                int alto = getHeight();

                if (imagenFondo != null) {
                    int imgAncho = imagenFondo.getWidth(null);
                    int imgAlto = imagenFondo.getHeight(null);
                    double escala = Math.max((double) ancho / imgAncho, (double) alto / imgAlto);
                    int wEscalado = (int) Math.ceil(imgAncho * escala);
                    int hEscalado = (int) Math.ceil(imgAlto * escala);
                    int x = (ancho - wEscalado) / 2;
                    int y = (alto - hEscalado) / 2;
                    g.drawImage(imagenFondo, x, y, wEscalado, hEscalado, this);

                    Graphics2D g2 = (Graphics2D) g;
                    g2.setColor(new Color(0, 0, 0, 110));
                    g2.fillRect(0, 0, ancho, alto);
                } else {
                    g.setColor(AppStyle.getColorFranja());
                    g.fillRect(0, 0, ancho, alto);
                }
            }
        };
        franja.setOpaque(false);
        franja.setPreferredSize(new Dimension(10, ALTO_FRANJA));
        franja.setBorder(new EmptyBorder(0, 25, 0, 25));

        // --- Textos superpuestos ---
        JPanel panelTextos = new JPanel();
        panelTextos.setLayout(new BoxLayout(panelTextos, BoxLayout.Y_AXIS));
        panelTextos.setOpaque(false);

        JLabel lblBienvenida = new JLabel("Bienvenido, " + paciente.getNombre());
        lblBienvenida.setFont(AppStyle.getFuenteTitulo());
        lblBienvenida.setForeground(AppStyle.getColorFranjaTexto());
        lblBienvenida.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Panel del Paciente");
        lblSubtitulo.setFont(AppStyle.getFuenteSubtitulo());
        lblSubtitulo.setForeground(new Color(255, 255, 255, 220));
        lblSubtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTextos.add(Box.createVerticalGlue());
        panelTextos.add(lblBienvenida);
        panelTextos.add(Box.createRigidArea(new Dimension(0, 4)));
        panelTextos.add(lblSubtitulo);
        panelTextos.add(Box.createVerticalGlue());

        franja.add(panelTextos, BorderLayout.WEST);
        return franja;
    }

    private Image cargarImagen(String ruta) {
        try {
            URL recurso = getClass().getResource(ruta);
            Image imagen = (recurso != null)
                    ? new ImageIcon(recurso).getImage()
                    : new ImageIcon(ruta).getImage();
            return (imagen.getWidth(null) > 0) ? imagen : null;
        } catch (Exception e) {
            return null;
        }
    }


    private JPanel crearTarjetaHistorial() {
        JPanel tarjeta = AppStyle.crearContenedorTarjeta("Mi Historial Médico");

        areaHistorial = new JTextArea(10, 40);
        areaHistorial.setEditable(false);
        areaHistorial.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaHistorial.setBackground(new Color(250, 250, 250));
        areaHistorial.setLineWrap(true);
        areaHistorial.setWrapStyleWord(true);
        areaHistorial.setBorder(new EmptyBorder(8, 8, 8, 8));
        areaHistorial.setText(controller.obtenerHistorialFormateado(paciente.getCedula()));

        JScrollPane scroll = new JScrollPane(areaHistorial);
        scroll.setBorder(new LineBorder(AppStyle.getAmarilloLeve(), 1));
        tarjeta.add(scroll);

        return tarjeta;
    }

    private JPanel crearTarjetaCalificacion() {
        JPanel tarjeta = AppStyle.crearContenedorTarjeta("Calificar Atención");

        JLabel lblIdTurno = new JLabel("ID del Turno");
        lblIdTurno.setFont(AppStyle.getFuenteNormal());
        lblIdTurno.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblIdTurno.setForeground(AppStyle.getColorTituloTarjeta());

        txtIdTurno = new JTextField();
        txtIdTurno.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        txtIdTurno.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtIdTurno.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getAmarilloLeve(), 1),
                new EmptyBorder(4, 8, 4, 8)));

        JLabel lblEstrellas = new JLabel("Estrellas");
        lblEstrellas.setFont(AppStyle.getFuenteNormal());
        lblEstrellas.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblEstrellas.setForeground(AppStyle.getColorTituloTarjeta());


        JPanel panelEstrellas = crearPanelEstrellas(
                estrellasSeleccionadas,
                valor -> estrellasSeleccionadas = valor
        );

        JLabel lblComentario = new JLabel("Comentario");
        lblComentario.setFont(AppStyle.getFuenteNormal());
        lblComentario.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblComentario.setForeground(AppStyle.getColorTituloTarjeta());

        txtComentario = new JTextArea(3, 30);
        txtComentario.setLineWrap(true);
        txtComentario.setWrapStyleWord(true);
        txtComentario.setFont(AppStyle.getFuenteNormal());
        txtComentario.setBorder(new EmptyBorder(6, 6, 6, 6));

        JScrollPane scrollComentario = new JScrollPane(txtComentario);
        scrollComentario.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollComentario.setBorder(new LineBorder(AppStyle.getAzulOscuro(), 1));
        scrollComentario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JButton btnCalificar = AppStyle.crearBotonEstilizado("Enviar Calificación", AppStyle.getColorBotonPrimario());
        btnCalificar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnCalificar.addActionListener(e -> ejecutarCalificacion());

        tarjeta.add(lblIdTurno);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 4)));
        tarjeta.add(txtIdTurno);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 12)));
        tarjeta.add(lblEstrellas);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 4)));
        tarjeta.add(panelEstrellas);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 12)));
        tarjeta.add(lblComentario);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 4)));
        tarjeta.add(scrollComentario);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 15)));
        tarjeta.add(btnCalificar);

        return tarjeta;
    }

    /**
     * Crea el panel de 5 estrellas clicables.
     * @param estrellasIniciales cuántas estrellas empiezan pintadas (0 = ninguna)
     * @param alSeleccionar      se ejecuta cada vez que el usuario hace clic en una estrella,
     *                           recibe el valor elegido (1 a 5)
     */
    private JPanel crearPanelEstrellas(int estrellasIniciales, IntConsumer alSeleccionar) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        panel.setOpaque(false);

        IconoEstrella[] estrellas = new IconoEstrella[5];
        int[] seleccionActual = { estrellasIniciales }; // truco para modificar dentro del lambda

        for (int i = 0; i < 5; i++) {
            final int valor = i + 1;
            IconoEstrella estrella = new IconoEstrella(32); // 32 = tamaño en px
            estrella.setColor(valor <= estrellasIniciales ? AppStyle.getColorEstrellaOn() : AppStyle.getColorEstrellaOff());
            estrella.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            estrella.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    seleccionActual[0] = valor;
                    pintarEstrellas(estrellas, valor);
                    alSeleccionar.accept(valor); // <-- le avisa al Dashboard
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    pintarEstrellas(estrellas, valor);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    pintarEstrellas(estrellas, seleccionActual[0]);
                }
            });
            estrellas[i] = estrella;
            panel.add(estrella);
        }

        return panel;
    }

    private void pintarEstrellas(IconoEstrella[] estrellas, int cantidad) {
        for (int i = 0; i < estrellas.length; i++) {
            estrellas[i].setColor(i < cantidad ? AppStyle.getColorEstrellaOn() : AppStyle.getColorEstrellaOff());
        }
    }

    private JButton crearBotonSalir() {
        JButton btnSalir = AppStyle.crearBotonEstilizado("Cerrar Sesión / Salir", AppStyle.getColorBotonSalir());
        btnSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSalir.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro que desea salir?",
                    "Confirmar salida",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirmacion == JOptionPane.YES_OPTION) {
                dispose();
                Login_Inicio login = new Login_Inicio(new SystemController());
                login.setVisible(true);
            }
        });
        return btnSalir;
    }

    private void ejecutarCalificacion() {
        try {
            String id = txtIdTurno.getText();
            int estrellas = estrellasSeleccionadas;
            String comentario = txtComentario.getText();

            String resultado = controller.procesarCalificacion(id, estrellas, comentario);

            JOptionPane.showMessageDialog(this, resultado);

            if (resultado.contains("exitosamente")) {
                txtIdTurno.setText("");
                txtComentario.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}