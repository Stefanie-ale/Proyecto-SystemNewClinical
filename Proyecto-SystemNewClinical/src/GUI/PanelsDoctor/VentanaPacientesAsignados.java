
package GUI.PanelsDoctor;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

import MODEL.Turno;
import MODEL.TipoUrgencia;
import CONTROLADOR.DoctorController;
import MODEL.Doctor;
import MODEL.Paciente;
import INFRAESTRUCTURE.AppStyle;
import INFRAESTRUCTURE.RoundedPanel;

public class VentanaPacientesAsignados extends JPanel {

    private DoctorController controller;
    private Doctor doctorActual;
    private JTable tablaPacientes;
    private DefaultTableModel modeloTabla;
    private List<Turno> turnosActuales;

    // ---------- Colores según nivel de urgencia (MODEL.TipoUrgencia) ----------
    private final Color ROJO_URGENCIA = new Color(198, 40, 40);      // ALTA
    private final Color NARANJA_URGENCIA = new Color(230, 126, 34);  // MODERADA
    private final Color AMARILLO_URGENCIA = new Color(200, 160, 0);  // LEVE
    private final Color VERDE_URGENCIA = new Color(46, 125, 50);     // BAJA
    private final Color GRIS_URGENCIA = new Color(97, 97, 97);       // Desconocida / sin dato

    public VentanaPacientesAsignados(DoctorController controller, Doctor doctorActual) {
        this.controller = controller;
        this.doctorActual = doctorActual;

        setOpaque(false);
        setLayout(new BorderLayout(0, 14));

        add(buildEncabezado(), BorderLayout.NORTH);
        add(buildTablaCard(), BorderLayout.CENTER);

        cargarPacientesAutomaticamente();
    }

    // ---------------- Encabezado del panel ----------------
    private JPanel buildEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Mis pacientes asignados");
        titulo.setFont(new Font("Century Gothic", Font.BOLD, 16));
        titulo.setForeground(AppStyle.getAzulOscuro());
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Dr(a). " + safeNombreDoctor());
        subtitulo.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        subtitulo.setForeground(AppStyle.getTextoSuave());
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(2));
        textos.add(subtitulo);

        JButton btnActualizar = new JButton("⟳ Actualizar");
        btnActualizar.setFont(new Font("Century Gothic", Font.BOLD, 12));
        btnActualizar.setForeground(AppStyle.getBlanco());
        btnActualizar.setBackground(AppStyle.getAzulOscuro());
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btnActualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnActualizar.setBackground(AppStyle.getAzulOscuro2());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnActualizar.setBackground(AppStyle.getAzulOscuro());
            }
        });
        btnActualizar.addActionListener(e -> cargarPacientesAutomaticamente());

        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(btnActualizar, BorderLayout.EAST);
        return encabezado;
    }

    private String safeNombreDoctor() {
        try {
            return doctorActual.getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    // ---------------- Card blanca con la tabla ----------------
    private JPanel buildTablaCard() {
       RoundedPanel card = new RoundedPanel(new BorderLayout(), 16, AppStyle.getBlanco());
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(AppStyle.getRosaClaro2(), 1, true),
                BorderFactory.createEmptyBorder(6, 6, 6, 6)));

        String[] columnas = {"ID Turno", "Nombre Paciente", "Urgencia", "Fecha Registro", "Acción"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Solo la columna del botón es "editable" (para poder hacer clic)
            }
        };

        tablaPacientes = new JTable(modeloTabla);
        tablaPacientes.setRowHeight(38);
        tablaPacientes.setShowGrid(false);
        tablaPacientes.setIntercellSpacing(new Dimension(0, 0));
        tablaPacientes.setFont(new Font("Century Gothic", Font.PLAIN, 13));
        tablaPacientes.setForeground(AppStyle.getAzulOscuro());
        tablaPacientes.setSelectionBackground(AppStyle.getRosaClaro());
        tablaPacientes.setSelectionForeground(AppStyle.getAzulOscuro());
        tablaPacientes.setFillsViewportHeight(true);

        JTableHeader header = tablaPacientes.getTableHeader();
        header.setFont(new Font("Century Gothic", Font.BOLD, 13));
        header.setForeground(AppStyle.getBlanco());
        header.setBackground(AppStyle.getAzulOscuro());
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 38));
        header.setReorderingAllowed(false);

        // Filas con color alterno + resaltado suave
        tablaPacientes.setDefaultRenderer(Object.class, new FilaAlternaRenderer());

        // Renderer y editor: botón de acción dibujado en cada fila
        tablaPacientes.getColumnModel().getColumn(4).setCellRenderer(new BotonRenderer());
        tablaPacientes.getColumnModel().getColumn(4).setCellEditor(new BotonEditor());

        JScrollPane scroll = new JScrollPane(tablaPacientes);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(AppStyle.getBlanco());

        card.add(scroll, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    private void cargarPacientesAutomaticamente() {
        turnosActuales = controller.obtenerMisPacientes(controller.getColaCentral(), doctorActual);
        modeloTabla.setRowCount(0);
        for (Turno t : turnosActuales) {
            modeloTabla.addRow(new Object[]{
                    t.getId(),
                    t.getPaciente().getNombre(),
                    t.getUrgencia(),
                    t.getHoraRegistro(),
                    "Ver Historial"
            });
        }
    }

    private void abrirHistorial(int fila) {
        if (fila < 0 || fila >= turnosActuales.size()) {
            JOptionPane.showMessageDialog(this, "Selecciona un paciente de la lista primero.");
            return;
        }

        Turno turnoSeleccionado = turnosActuales.get(fila);
        Paciente p = turnoSeleccionado.getPaciente();
        if (p != null) {
            VentanaHistorialPacientes vConsulta = new VentanaHistorialPacientes(controller, p);
            vConsulta.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "El paciente asociado a este turno no existe.");
        }
    }

    /**
     * Determina el color según el enum TipoUrgencia del turno.
     */
    private Color colorSegunUrgencia(Object urgenciaObj) {
        if (!(urgenciaObj instanceof TipoUrgencia)) {
            return GRIS_URGENCIA;
        }

        TipoUrgencia urgencia = (TipoUrgencia) urgenciaObj;
        switch (urgencia) {
            case ALTA:
                return ROJO_URGENCIA;
            case MODERADA:
                return NARANJA_URGENCIA;
            case LEVE:
                return AMARILLO_URGENCIA;
            case BAJA:
                return VERDE_URGENCIA;
            default:
                return GRIS_URGENCIA;
        }
    }

    // ---------- Renderer de filas: alterna color de fondo para mejor lectura ----------
    private class FilaAlternaRenderer extends javax.swing.table.DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
            if (isSelected) {
                c.setBackground(AppStyle.getRosaClaro());
            } else {
                c.setBackground(row % 2 == 0 ? AppStyle.getBlanco() : AppStyle.getRosaClaro());
            }
            setForeground(AppStyle.getAzulOscuro());
            return c;
        }
    }

    // ---------- Renderer: cómo se ve el botón dentro de la celda ----------
    private class BotonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public BotonRenderer() {
            setText("Ver Historial");
            setFont(new Font("Century Gothic", Font.BOLD, 12));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Object urgencia = table.getModel().getValueAt(row, 2); // Columna "Urgencia"
            setBackground(colorSegunUrgencia(urgencia));
            return this;
        }
    }

    // ---------- Editor: qué pasa cuando se hace clic en el botón ----------
    private class BotonEditor extends DefaultCellEditor {
        private JButton boton;
        private int filaActual;

        public BotonEditor() {
            super(new JCheckBox()); // Requerido por DefaultCellEditor, no se usa visualmente
            boton = new JButton("Ver Historial");
            boton.setFont(new Font("Century Gothic", Font.BOLD, 12));
            boton.setForeground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

            boton.addActionListener((ActionEvent e) -> {
                fireEditingStopped(); // Cierra el modo edición de la celda
                abrirHistorial(filaActual);
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            this.filaActual = row;
            Object urgencia = table.getModel().getValueAt(row, 2); // Columna "Urgencia"
            boton.setBackground(colorSegunUrgencia(urgencia));
            return boton;
        }

        @Override
        public Object getCellEditorValue() {
            return "Ver Historial";
        }
    }

    
}