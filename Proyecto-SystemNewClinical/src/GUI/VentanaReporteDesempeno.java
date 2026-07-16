
package GUI;
 
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import CONTROLADOR.SystemController;
import MODEL.Doctor;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;
import INFRAESTRUCTURE.EstrellasRenderer;

public class VentanaReporteDesempeno extends JDialog {
 
    private SystemController controlador;
    private JTable tablaReporte;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
 
   
 
    public VentanaReporteDesempeno(SystemController controlador) {
        this.controlador = controlador;
 
        setTitle("Reporte de Desempeño Médico");
        setModal(true);
 
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 16));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(panelPrincipal);
 
        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildContenido(), BorderLayout.CENTER);
        panelPrincipal.add(buildFooter(), BorderLayout.SOUTH);
 
        cargarReporte();
 
        setSize(560, 480);
        setLocationRelativeTo(null);
    }
 
    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 16, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
 
        JLabel titulo = new JLabel("Reporte de desempeño médico");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 19));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JLabel subtitulo = new JLabel("Calificación promedio por doctor");
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getRosaClaro2());
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);
 
        header.add(textos, BorderLayout.WEST);
        return header;
    }
 
    private JPanel buildContenido() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 12), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
 
        lblTotal = new JLabel("Cargando reporte...");
        lblTotal.setFont(new Font("Century Gothic", Font.BOLD, 12));
        lblTotal.setForeground(AppStyle.getAzulOscuro());
 
        card.add(lblTotal, BorderLayout.NORTH);
        card.add(buildTabla(), BorderLayout.CENTER);
 
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }
 
    private JScrollPane buildTabla() {
        String[] columnas = {"Nombre del doctor", "Calificación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
 
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 1 ? Double.class : String.class;
            }
        };
        tablaReporte = new JTable(modeloTabla);
        tablaReporte.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        tablaReporte.setRowHeight(38);
        tablaReporte.setForeground(AppStyle.getAzulOscuro());
        tablaReporte.setGridColor(AppStyle.getRosaClaro2());
        tablaReporte.setSelectionBackground(AppStyle.getRosaClaro2());
        tablaReporte.setSelectionForeground(AppStyle.getAzulOscuro());
        tablaReporte.setShowVerticalLines(false);
 
        // Columna de calificación dibujada con estrellas
        tablaReporte.getColumnModel().getColumn(1).setCellRenderer(new EstrellasRenderer());
        tablaReporte.getColumnModel().getColumn(1).setPreferredWidth(220);
 
        JTableHeader header = tablaReporte.getTableHeader();
        header.setFont(new Font("Century Gothic", Font.BOLD, 13));
        header.setBackground(AppStyle.getAzulOscuro());
        header.setForeground(AppStyle.getBlanco());
        header.setPreferredSize(new Dimension(0, 34));
 
        JScrollPane scroll = new JScrollPane(tablaReporte);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));
        return scroll;
    }
 
    // ---------------- Botón cerrar ----------------
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        footer.setBackground(AppStyle.getRosaClaro());
 
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Century Gothic", Font.BOLD, 13));
        btnCerrar.setBackground(AppStyle.getAzulOscuro());
        btnCerrar.setForeground(AppStyle.getBlanco());
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(9, 26, 9, 26));
        btnCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnCerrar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        btnCerrar.addActionListener(e -> dispose());
 
        footer.add(btnCerrar);
        return footer;
    }
 

    private void cargarReporte() {
        List<Doctor> lista = controlador.obtenerReporteDesempeño();
 
        modeloTabla.setRowCount(0);
 
        for (Doctor d : lista) {
            modeloTabla.addRow(new Object[]{d.getNombre(), d.getPromedioEstrellas()});
        }
 
        lblTotal.setText(lista.size() + " doctor(es) evaluado(s)");
    }
 
    
   
}
 