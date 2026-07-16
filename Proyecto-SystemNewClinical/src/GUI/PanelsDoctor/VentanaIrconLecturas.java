package GUI.PanelsDoctor;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import TDAS.Cola;
import TDAS.PilaEnlazada;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;
public class VentanaIrconLecturas extends JFrame {

    // TDA Cola propia del proyecto: 
    private Cola<String> colaRecomendaciones = new Cola<>();
    private PilaEnlazada<String> pilaLeidos = new PilaEnlazada<>();

    private JLabel lblSiguiente;
    private JLabel lblContadorPendientes;
    private JTextArea areaHistorialLecturas;
    private JButton btnLeerSiguiente;

    public VentanaIrconLecturas() {
        setTitle("Rincón de Lectura del Doctor");
        setSize(560, 620);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        cargarRecomendacionesIniciales();

        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 16));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        setContentPane(panelPrincipal);

        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildCuerpo(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooter(), BorderLayout.SOUTH);

        actualizarVista();
    }

    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 18, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("📚 Rincón de lectura");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 20));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Recomendaciones de lectura médica · System New Clinical");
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

    // ---------------- Cuerpo: próxima lectura + historial ----------------
    private JPanel buildCuerpo() {
        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);

        cuerpo.add(buildTarjetaSiguiente(), BorderLayout.NORTH);
        cuerpo.add(buildTarjetaHistorial(), BorderLayout.CENTER);
        return cuerpo;
    }

    // ---------------- Tarjeta: próxima en la cola ----------------
    private JPanel buildTarjetaSiguiente() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 10), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JPanel filaTitulo = new JPanel(new BorderLayout());
        filaTitulo.setOpaque(false);

        JLabel tituloCard = new JLabel("Próxima en la cola");
        tituloCard.setFont(new Font("Century Gothic", Font.BOLD, 14));
        tituloCard.setForeground(AppStyle.getAzulOscuro());

        lblContadorPendientes = new JLabel();
        lblContadorPendientes.setFont(new Font("Century Gothic", Font.BOLD, 12));
        lblContadorPendientes.setForeground(AppStyle.getBlanco());
        lblContadorPendientes.setOpaque(true);
        lblContadorPendientes.setBackground(AppStyle.getRosa());
        lblContadorPendientes.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));

        filaTitulo.add(tituloCard, BorderLayout.WEST);
        filaTitulo.add(lblContadorPendientes, BorderLayout.EAST);

        RoundedPanel destacado = new RoundedPanel(new BorderLayout(), 12, AppStyle.getRosaClaro());
        destacado.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        lblSiguiente = new JLabel();
        lblSiguiente.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        lblSiguiente.setForeground(AppStyle.getAzulOscuro());
        destacado.add(lblSiguiente, BorderLayout.CENTER);

        card.add(filaTitulo, BorderLayout.NORTH);
        card.add(destacado, BorderLayout.CENTER);
        return card;
    }

    // ---------------- Tarjeta: historial de lecturas ----------------
    private JPanel buildTarjetaHistorial() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 10), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JLabel tituloCard = new JLabel("Historial de lecturas");
        tituloCard.setFont(new Font("Century Gothic", Font.BOLD, 14));
        tituloCard.setForeground(AppStyle.getAzulOscuro());

        JLabel subtituloCard = new JLabel("Más reciente arriba");
        subtituloCard.setFont(new Font("Century Gothic", Font.PLAIN, 11));
        subtituloCard.setForeground(AppStyle.getTextoSuave());

        JPanel encabezadoCard = new JPanel();
        encabezadoCard.setOpaque(false);
        encabezadoCard.setLayout(new BoxLayout(encabezadoCard, BoxLayout.Y_AXIS));
        tituloCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtituloCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        encabezadoCard.add(tituloCard);
        encabezadoCard.add(subtituloCard);

        areaHistorialLecturas = new JTextArea();
        areaHistorialLecturas.setEditable(false);
        areaHistorialLecturas.setLineWrap(true);
        areaHistorialLecturas.setWrapStyleWord(true);
        areaHistorialLecturas.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        areaHistorialLecturas.setForeground(AppStyle.getAzulOscuro());
        areaHistorialLecturas.setBackground(AppStyle.getRosaClaro());
        areaHistorialLecturas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(areaHistorialLecturas);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));

        card.add(encabezadoCard, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    // ---------------- Pie: botón de acción ----------------
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        footer.setOpaque(false);

        btnLeerSiguiente = new JButton("Leer siguiente ");
        btnLeerSiguiente.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btnLeerSiguiente.setBackground(AppStyle.getAzulOscuro());
        btnLeerSiguiente.setForeground(AppStyle.getBlanco());
        btnLeerSiguiente.setFocusPainted(false);
        btnLeerSiguiente.setBorder(BorderFactory.createEmptyBorder(12, 34, 12, 34));
        btnLeerSiguiente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btnLeerSiguiente.isEnabled()) {
                    btnLeerSiguiente.setBackground(AppStyle.getAzulOscuro2());
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (btnLeerSiguiente.isEnabled()) {
                    btnLeerSiguiente.setBackground(AppStyle.getAzulOscuro());
                }
            }
        });
        btnLeerSiguiente.addActionListener(e -> leerSiguiente());

        footer.add(btnLeerSiguiente);
        return footer;
    }

    private int totalRecomendaciones = 5;
    private int leidasContador = 0;

    private void cargarRecomendacionesIniciales() {
        colaRecomendaciones.mete("\"Atlas de Anatomía Humana\" - Frank H. Netter");
        colaRecomendaciones.mete("Paper: \"Avances en triaje hospitalario digital\" (2025)");
        colaRecomendaciones.mete("\"Harrison. Principios de Medicina Interna\"");
        colaRecomendaciones.mete("Paper: \"Estructuras de datos aplicadas a sistemas clínicos\"");
        colaRecomendaciones.mete("\"Cómo evitar el burnout médico\" - guía breve");
    }

    private void leerSiguiente() {
        if (colaRecomendaciones.estaVacia()) {
            JOptionPane.showMessageDialog(this,
                    "¡Ya leíste todas las recomendaciones disponibles! ",
                    "Cola vacía", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String leido = colaRecomendaciones.saca();
        pilaLeidos.push(leido);
        leidasContador++;

        actualizarVista();
    }

    private void actualizarVista() {
        lblSiguiente.setText(colaRecomendaciones.estaVacia()
                ? "No hay más recomendaciones pendientes."
                : "<html>" + colaRecomendaciones.consultarInicio() + "</html>");

        String textoHistorial = pilaLeidos.mostrarComoTexto();
        areaHistorialLecturas.setText(!textoHistorial.isEmpty() ? textoHistorial : "Aún no has leído nada hoy.");

        int pendientes = Math.max(0, totalRecomendaciones - leidasContador);
        lblContadorPendientes.setText(pendientes + " pendientes");
        btnLeerSiguiente.setEnabled(!colaRecomendaciones.estaVacia());
    }

}