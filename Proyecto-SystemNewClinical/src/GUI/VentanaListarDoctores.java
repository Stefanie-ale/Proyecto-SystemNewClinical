package GUI;
 
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import CONTROLADOR.SystemController;
import MODEL.Doctor;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;
 
public class VentanaListarDoctores extends JDialog {
 
    private SystemController controlador;
    private JTextField txtEspecialidad = new JTextField(15);
    private JTable tablaDoctores;
    private DefaultTableModel modeloTabla;
    private JLabel lblEstado;
 
    public VentanaListarDoctores(SystemController controlador) {
        this.controlador = controlador;
 
        setTitle("Buscar Doctores por Especialidad");
        setModal(true);
 
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 16));
        panelPrincipal.setBackground(AppStyle.getRosaClaro());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(panelPrincipal);
 
        panelPrincipal.add(buildHeader(), BorderLayout.NORTH);
        panelPrincipal.add(buildContenido(), BorderLayout.CENTER);
 
        setSize(620, 480);
        setLocationRelativeTo(null);
 
        // Buscar automáticamente al escribir (búsqueda en vivo)
        txtEspecialidad.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrarEnVivo(); }
            public void removeUpdate(DocumentEvent e) { filtrarEnVivo(); }
            public void changedUpdate(DocumentEvent e) { filtrarEnVivo(); }
        });
    }
 
    // ---------------- Encabezado ----------------
    private JPanel buildHeader() {
        RoundedPanel header = new RoundedPanel(new BorderLayout(), 16, AppStyle.getAzulOscuro());
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
 
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
 
        JLabel titulo = new JLabel("Doctores por especialidad");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 19));
        titulo.setForeground(AppStyle.getBlanco());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JLabel subtitulo = new JLabel("Escribe una especialidad y verás los resultados al instante");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getRosaClaro2());
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);
 
        header.add(textos, BorderLayout.WEST);
        return header;
    }
 
    // ---------------- Card con buscador + tabla ----------------
    private JPanel buildContenido() {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 14), 18, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
 
        card.add(buildBuscador(), BorderLayout.NORTH);
        card.add(buildTabla(), BorderLayout.CENTER);
 
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }
 
    private JPanel buildBuscador() {
        JPanel panel = new JPanel(new BorderLayout(10, 8));
        panel.setOpaque(false);
 
        JLabel lbl = new JLabel("Especialidad");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(AppStyle.getAzulOscuro());
 
        txtEspecialidad.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtEspecialidad.setBackground(AppStyle.getRosaClaro());
        txtEspecialidad.setForeground(AppStyle.getAzulOscuro());
        txtEspecialidad.setCaretColor(AppStyle.getAzulOscuro());
        txtEspecialidad.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
 
        lblEstado = new JLabel("Escribe para buscar (ej. Cardiología)");
        lblEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblEstado.setForeground(AppStyle.getTextoSuave());
 
        JPanel top = new JPanel(new BorderLayout(0, 6));
        top.setOpaque(false);
        top.add(lbl, BorderLayout.NORTH);
        top.add(txtEspecialidad, BorderLayout.CENTER);
 
        panel.add(top, BorderLayout.CENTER);
        panel.add(lblEstado, BorderLayout.SOUTH);
        return panel;
    }
 
    private JScrollPane buildTabla() {
        String[] columnas = {"ID", "Nombre", "Horario"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaDoctores = new JTable(modeloTabla);
        tablaDoctores.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaDoctores.setRowHeight(28);
        tablaDoctores.setForeground(AppStyle.getAzulOscuro());
        tablaDoctores.setGridColor(AppStyle.getRosaClaro2());
        tablaDoctores.setSelectionBackground(AppStyle.getRosa());
        tablaDoctores.setSelectionForeground(AppStyle.getBlanco());
        tablaDoctores.setShowVerticalLines(false);
 
        JTableHeader header = tablaDoctores.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(AppStyle.getAzulOscuro());
        header.setForeground(AppStyle.getBlanco());
        header.setPreferredSize(new Dimension(0, 32));
 
        JScrollPane scroll = new JScrollPane(tablaDoctores);
        scroll.setBorder(new LineBorder(AppStyle.getRosaClaro2(), 1, true));
        return scroll;
    }
 
    // ---------------- Búsqueda en vivo mientras escribe ----------------
    private void filtrarEnVivo() {
        String esp = txtEspecialidad.getText().trim();
        modeloTabla.setRowCount(0);
 
        if (esp.isEmpty()) {
            lblEstado.setText("Escribe para buscar (ej. Cardiología)");
            lblEstado.setForeground(AppStyle.getTextoSuave());
            return;
        }
 
        List<Doctor> lista = controlador.obtenerListaDoctoresPorEspecialidad(esp);
 
        if (lista.isEmpty()) {
            lblEstado.setText("Sin resultados para \"" + esp + "\"");
            lblEstado.setForeground(AppStyle.getRosa());
        } else {
            for (Doctor d : lista) {
                modeloTabla.addRow(new Object[]{d.getId(), d.getNombre(), d.getHorario()});
            }
            lblEstado.setText(lista.size() + " doctor(es) encontrado(s)");
            lblEstado.setForeground(AppStyle.getAzulOscuro());
        }
    }
 
}
 