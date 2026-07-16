package GUI;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import CONTROLADOR.SystemController;
import MODEL.Paciente;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel; 
import INFRAESTRUCTURE.PrioridadRenderer;


public class VentanaListarPacientes extends JDialog {
 
    private SystemController controlador;
    private JTable tablaPacientes;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
 

    public VentanaListarPacientes(SystemController controlador) {
        this.controlador = controlador;
 
        setTitle("Listado de Pacientes");
        setModal(true);
 
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 16));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(panelPrincipal);
 
        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildContenido(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooter(), BorderLayout.SOUTH);
 
        cargarDatos();
 
        setSize(680, 500);
        setLocationRelativeTo(null);
    }
 
    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 16, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
 
        JLabel titulo = new JLabel("Listado de pacientes");
        titulo.setFont(new Font("Centhury Gothic", Font.BOLD, 19));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JLabel subtitulo = new JLabel("Todos los pacientes registrados en el sistema");
        subtitulo.setFont(new Font("Centhury Gothic", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getRosaClaro2());
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);
 
        header.add(textos, BorderLayout.WEST);
        return header;
    }
 
    // ---------------- Card con la tabla ----------------
    private JPanel buildContenido() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 12), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
 
        lblTotal = new JLabel("Cargando pacientes...");
        lblTotal.setFont(new Font("Centhury Gothic", Font.BOLD, 12));
        lblTotal.setForeground(AppStyle.getAzulOscuro());
 
        card.add(lblTotal, BorderLayout.NORTH);
        card.add(buildTabla(), BorderLayout.CENTER);
 
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }
 
    private JScrollPane buildTabla() {
        String[] columnas = {"Cédula", "Nombre", "Prioridad", "Síntoma"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaPacientes = new JTable(modeloTabla);
        tablaPacientes.setFont(new Font("Centhury Gothic", Font.PLAIN, 13));
        tablaPacientes.setRowHeight(30);
        tablaPacientes.setForeground(AppStyle.getAzulOscuro());
        tablaPacientes.setGridColor(AppStyle.getRosaClaro2());
        tablaPacientes.setSelectionBackground(AppStyle.getRosa());
        tablaPacientes.setSelectionForeground(AppStyle.getBlanco());
        tablaPacientes.setShowVerticalLines(false);
 
        // Columna "Prioridad" con chip de color según nivel
        tablaPacientes.getColumnModel().getColumn(2).setCellRenderer(new PrioridadRenderer());
 
        JTableHeader header = tablaPacientes.getTableHeader();
        header.setFont(new Font("Centhury Gothic", Font.BOLD, 13));
        header.setBackground(AppStyle.getAzulOscuro());
        header.setForeground(AppStyle.getBlanco());
        header.setPreferredSize(new Dimension(0, 34));
 
        JScrollPane scroll = new JScrollPane(tablaPacientes);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));
        return scroll;
    }
 
    // ---------------- Botón cerrar ----------------
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        footer.setBackground(AppStyle.getRosaClaro());
 
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Centhury Gothic", Font.BOLD, 13));
        btnCerrar.setBackground(AppStyle.getAzulOscuro());
        btnCerrar.setForeground(AppStyle.getBlanco());
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(9, 26, 9, 26));
        btnCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro2());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        btnCerrar.addActionListener(e -> dispose());
 
        footer.add(btnCerrar);
        return footer;
    }
 
    // ---------------- Cargar datos desde el controlador ----------------
    private void cargarDatos() {
        List<Paciente> lista = controlador.obtenerListaPacientes();
 
        modeloTabla.setRowCount(0); // Limpiamos la tabla
 
        for (Paciente p : lista) {
            String prioTxt = p.getPrioridad() == 4 ? "Alta" :
                             p.getPrioridad() == 3 ? "Moderada" :
                             p.getPrioridad() == 2 ? "Leve" : "Baja";
 
            modeloTabla.addRow(new Object[]{
                p.getCedula(),
                p.getNombre(),
                prioTxt,
                p.getSintoma()
            });
        }
 
        lblTotal.setText(lista.size() + " paciente(s) registrado(s)");
    }
 
}
 